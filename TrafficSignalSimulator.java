import java.util.*;
import java.io.*;

public class TrafficSignalSimulator {
    private CircularQueue signalQueue;
    private RoadGraph roadGraph;

    private PriorityQueue<EmergencyRequest> emergencyQueue;

    private String currentRoad;
    private boolean emergencyMode;

    private final String CONFIG_FILE = "traffic_signal.txt";

    public TrafficSignalSimulator() {
        roadGraph = new RoadGraph();

        emergencyQueue = new PriorityQueue<>();

        String[] phases = loadConfiguration();

        signalQueue = new CircularQueue(phases);

        currentRoad = signalQueue.peek();
        emergencyMode = false;
    }

    // Load signal configuration from file
    private String[] loadConfiguration() {
        List<String> phases = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(CONFIG_FILE))) {
            String line;

            while ((line = br.readLine()) != null) {
                line = line.trim();

                if (!line.isEmpty() && roadGraph.isValidRoad(line)) {
                    phases.add(line);
                }
            }

            System.out.println("Signal configuration loaded successfully.");

        } catch (IOException e) {
            System.out.println("Configuration file not found. Using default configuration.");

            phases.add("North");
            phases.add("East");
            phases.add("South");
            phases.add("West");
        }

        if (phases.isEmpty()) {
            phases.add("North");
        }

        return phases.toArray(new String[0]);
    }

    // Start the simulator
    public void startSimulation() {
        System.out.println("\nTraffic Signal Simulator Started!");
        displayStatus();
    }

    // Move to the next normal signal phase
    public void nextPhase() {
        if (!emergencyQueue.isEmpty()) {
            processEmergency();
            return;
        }

        currentRoad = signalQueue.next();

        if (currentRoad == null) {
            System.out.println("No signal phases configured.");
            return;
        }

        System.out.println("\nNext signal phase: " + currentRoad + " GREEN");
        displayStatus();
    }

    // Request emergency priority
    public void requestEmergency(String road, String vehicleType, int priority) {
        road = normalizeRoadName(road);

        if (!roadGraph.isValidRoad(road)) {
            System.out.println("Invalid road. Request ignored.");
            return;
        }

        EmergencyRequest request =
                new EmergencyRequest(road, vehicleType, priority);

        emergencyQueue.offer(request);

        System.out.println("\nEmergency request added successfully!");
        System.out.println(request);
    }

    // Process the highest-priority emergency request
    private void processEmergency() {
        EmergencyRequest request = emergencyQueue.poll();

        if (request == null) {
            return;
        }

        String emergencyRoad = request.getRoad();

        System.out.println("\n========== EMERGENCY ==========");
        System.out.println("Vehicle: " + request.getVehicleType());
        System.out.println("Road: " + emergencyRoad);

        if (currentRoad.equals(emergencyRoad)) {
            System.out.println("Emergency road is already GREEN.");
        } else {
            System.out.println("Performing safe signal transition...");
            currentRoad = emergencyRoad;
        }

        emergencyMode = true;

        System.out.println("Emergency Priority Granted!");
        displayStatus();
    }

    // End emergency mode
    public void endEmergency() {
        if (!emergencyMode) {
            System.out.println("No emergency is currently active.");
            return;
        }

        emergencyMode = false;

        System.out.println("\nEmergency mode ended.");

        currentRoad = signalQueue.peek();

        if (currentRoad == null) {
            currentRoad = "North";
        }

        displayStatus();
    }

    // Display signal status
    public void displayStatus() {
        System.out.println("\n========== SIGNAL STATUS ==========");

        for (String road : roadGraph.getRoads()) {
            if (road.equalsIgnoreCase(currentRoad)) {
                System.out.println(road + " : GREEN");
            } else {
                System.out.println(road + " : RED");
            }
        }

        if (emergencyMode) {
            System.out.println("MODE: EMERGENCY");
        } else {
            System.out.println("MODE: NORMAL");
        }
    }

    // Display emergency queue
    public void displayEmergencyQueue() {
        System.out.println("\n========== EMERGENCY QUEUE ==========");

        if (emergencyQueue.isEmpty()) {
            System.out.println("No pending emergency requests.");
            return;
        }

        for (EmergencyRequest request : emergencyQueue) {
            System.out.println(request);
        }
    }

    // Display graph
    public void displayRoadGraph() {
        roadGraph.displayGraph();
    }

    // Normalize road names
    private String normalizeRoadName(String road) {
        if (road == null) {
            return "";
        }

        road = road.trim();

        if (road.equalsIgnoreCase("north")) return "North";
        if (road.equalsIgnoreCase("east")) return "East";
        if (road.equalsIgnoreCase("south")) return "South";
        if (road.equalsIgnoreCase("west")) return "West";

        return road;
    }

    // Save current state on exit
    public void saveState() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CONFIG_FILE))) {

            for (String phase : signalQueue.getPhases()) {
                bw.write(phase);
                bw.newLine();
            }

            System.out.println("Simulator state saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving simulator state.");
        }
    }
}