import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        TrafficSignalSimulator simulator =
                new TrafficSignalSimulator();

        int choice;

        do {
            System.out.println("\n=================================");
            System.out.println("    TRAFFIC SIGNAL SIMULATOR");
            System.out.println("=================================");
            System.out.println("1. Start Simulation");
            System.out.println("2. Next Signal Phase");
            System.out.println("3. Request Emergency Priority");
            System.out.println("4. Display Signal Status");
            System.out.println("5. Display Road Connections");
            System.out.println("6. Display Emergency Queue");
            System.out.println("7. End Emergency Mode");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("Invalid input. Enter a number.");
                sc.next();
                System.out.print("Enter your choice: ");
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    simulator.startSimulation();
                    break;

                case 2:
                    simulator.nextPhase();
                    break;

                case 3:
                    System.out.print("Enter road (North/East/South/West): ");
                    String road = sc.nextLine();

                    System.out.print("Enter vehicle type (Ambulance/Fire Truck/Police): ");
                    String vehicle = sc.nextLine();

                    System.out.println("\nPriority Levels:");
                    System.out.println("1. Ambulance");
                    System.out.println("2. Fire Truck");
                    System.out.println("3. Police");

                    System.out.print("Enter priority (1-3): ");
                    int priority = sc.nextInt();
                    sc.nextLine();

                    if (priority < 1 || priority > 3) {
                        System.out.println("Invalid priority. Request rejected.");
                    } else {
                        simulator.requestEmergency(road, vehicle, priority);
                    }
                    break;

                case 4:
                    simulator.displayStatus();
                    break;

                case 5:
                    simulator.displayRoadGraph();
                    break;

                case 6:
                    simulator.displayEmergencyQueue();
                    break;

                case 7:
                    simulator.endEmergency();
                    break;

                case 8:
                    simulator.saveState();
                    System.out.println("Exiting Traffic Signal Simulator...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 8);

        sc.close();
    }
}