import java.util.*;

public class DijkstraTask {
    static class Node implements Comparable<Node> {
        String name;
        int distance;
        Node(String name, int distance) { this.name = name; this.distance = distance; }
        public int compareTo(Node other) { return Integer.compare(this.distance, other.distance); }
    }

    public static void solveDijkstra(Map<String, Map<String, Integer>> graph, String start, String end) {
        Map<String, Integer> distances = new HashMap<>();
        Map<String, String> prev = new HashMap<>();
        PriorityQueue<Node> pq = new PriorityQueue<>();

        for (String city : graph.keySet()) distances.put(city, Integer.MAX_VALUE);
        distances.put(start, 0);
        pq.add(new Node(start, 0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            if (current.name.equals(end)) break;

            for (Map.Entry<String, Integer> neighbor : graph.get(current.name).entrySet()) {
                int newDist = distances.get(current.name) + neighbor.getValue();
                if (newDist < distances.get(neighbor.getKey())) {
                    distances.put(neighbor.getKey(), newDist);
                    prev.put(neighbor.getKey(), current.name);
                    pq.add(new Node(neighbor.getKey(), newDist));
                }
            }
        }

        // Вывод пути
        List<String> path = new ArrayList<>();
        for (String at = end; at != null; at = prev.get(at)) path.add(at);
        Collections.reverse(path);

        System.out.println("Shortest: " + distances.get(end));
        System.out.println("Path: " + String.join(" -> ", path));
    }

    public static void main(String[] args) {
        Map<String, Map<String, Integer>> roads = new HashMap<>();
        roads.put("Edinburgh", Map.of("Stirling", 50, "Glasgow", 70, "Perth", 100));
        roads.put("Stirling", Map.of("Edinburgh", 50, "Glasgow", 50, "Perth", 40));
        roads.put("Glasgow", Map.of("Edinburgh", 70, "Stirling", 50));
        roads.put("Perth", Map.of("Edinburgh", 100, "Stirling", 40, "Dundee", 60));
        roads.put("Dundee", Map.of("Perth", 60));

        solveDijkstra(roads, "Edinburgh", "Dundee");
    }
}