import java.util.*;

public class GraphAlgorithms {
    private Map<String, List<String>> adjList = new LinkedHashMap<>();

    public void addNode(String node, String[] neighbors) {
        adjList.put(node, Arrays.asList(neighbors));
    }

    public void runDFS(String startNode) {
        Set<String> visited = new LinkedHashSet<>();
        System.out.print("DFS Visit Order: ");
        dfsRecursive(startNode, visited);
        System.out.println();
    }

    private void dfsRecursive(String node, Set<String> visited) {
        visited.add(node);
        System.out.print(node + " ");
        for (String neighbor : adjList.getOrDefault(node, new ArrayList<>())) {
            if (!visited.contains(neighbor)) {
                dfsRecursive(neighbor, visited);
            }
        }
    }

    public void runBFS(String startNode) {
        Set<String> visited = new LinkedHashSet<>();
        Queue<String> queue = new LinkedList<>();
        System.out.print("BFS Visit Order: ");

        visited.add(startNode);
        queue.add(startNode);

        while (!queue.isEmpty()) {
            String node = queue.poll();
            System.out.print(node + " ");
            for (String neighbor : adjList.getOrDefault(node, new ArrayList<>())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        GraphAlgorithms graph = new GraphAlgorithms();
        graph.addNode("A", new String[]{"C", "B", "D"});
        graph.addNode("B", new String[]{"A", "C", "E", "G"});
        graph.addNode("C", new String[]{"A", "B", "D"});
        graph.addNode("D", new String[]{"C", "A"});
        graph.addNode("E", new String[]{"G", "F", "B"});
        graph.addNode("F", new String[]{"G", "E"});
        graph.addNode("G", new String[]{"F", "B"});

        graph.runDFS("A");
        graph.runBFS("A");
    }
}