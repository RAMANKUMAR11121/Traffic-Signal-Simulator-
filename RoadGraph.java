import java.util.*;

public class RoadGraph {
    private Map<String, List<String>> graph;

    public RoadGraph() {
        graph = new HashMap<>();

        addRoad("North");
        addRoad("East");
        addRoad("South");
        addRoad("West");

        connectRoads("North", "East");
        connectRoads("North", "West");
        connectRoads("North", "South");

        connectRoads("East", "South");
        connectRoads("East", "West");

        connectRoads("South", "West");
    }

    public void addRoad(String road) {
        graph.putIfAbsent(road, new ArrayList<>());
    }

    public void connectRoads(String road1, String road2) {
        if (!graph.containsKey(road1) || !graph.containsKey(road2)) {
            return;
        }

        if (!graph.get(road1).contains(road2)) {
            graph.get(road1).add(road2);
        }

        if (!graph.get(road2).contains(road1)) {
            graph.get(road2).add(road1);
        }
    }

    public boolean isValidRoad(String road) {
        return graph.containsKey(road);
    }

    public List<String> getConnectedRoads(String road) {
        if (!isValidRoad(road)) {
            return Collections.emptyList();
        }

        return graph.get(road);
    }

    public void displayGraph() {
        System.out.println("\n========== ROAD GRAPH ==========");

        for (String road : graph.keySet()) {
            System.out.println(road + " -> " + graph.get(road));
        }
    }

    public Set<String> getRoads() {
        return graph.keySet();
    }
}