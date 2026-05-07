import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== ADS Assignment 4 ===");
            System.out.println("1. Run Task 3 (DFS & BFS Traversal)");
            System.out.println("2. Run Task 5 (Dijkstra's Algorithm)");
            System.out.println("0. Exit");
            System.out.print("Select a task: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    GraphAlgorithms.main(null);
                    break;
                case 2:
                    DijkstraTask.main(null);
                    break;
                case 0:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}