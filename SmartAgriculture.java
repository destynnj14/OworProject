import java.util.*;
// Use simulated farm records to demonstrate the algorithms together.
public class SmartAgriculture {
    public static void main(String[] args) {
        int[] ids = {101, 102, 103, 104};
        int[] moisture = {22, 48, 25, 60}, temperature = {31, 26, 30, 24};
        double[][] readings = new double[4][2];
        for (int i = 0; i < 4; i++) {
            readings[i][0] = moisture[i] / 100.0;
            readings[i][1] = temperature[i] / 50.0;
        }
        int[] labels = KMeans.fit(readings, 2, 20);
        var roads = List.of(List.of(new Dijkstra.Edge(1, 4), new Dijkstra.Edge(2, 8)), List.of(new Dijkstra.Edge(2, 2), new Dijkstra.Edge(3, 10)), List.of(new Dijkstra.Edge(3, 3)), List.<Dijkstra.Edge> of());
        Scanner s = new Scanner(System.in);
        while (true) {
            System.out.println("SIMULATED Smart Agriculture\n1 Sort moisture\n2 Search farm ID\n3 Route farm to distribution center\n4 Allocate irrigation\n5 Cluster farms\n0 Exit");
            if (!s.hasNextLine()) {
                break;
            }
            String choice = s.nextLine();
            switch (choice) {
                case "0":
                    return;
                case "1":
                    int[] sorted = moisture.clone();
                    MergeSort.sort(sorted);
                    for (int v: sorted) {
                        for (int i = 0; i < 4; i++) {
                            if (moisture[i] == v) {
                                System.out.println(ids[i] + ": " + v + "%");
                            }
                        }
                    }
                    break;
                case "2":
                    System.out.println("Farm ID?");
                    try {
                        int i = BinarySearch.search(ids, Integer.parseInt(s.nextLine()));
                        System.out.println(i<0 ? "Not found": ids[i] + " moisture=" + moisture[i] + " temperature=" + temperature[i] + " cluster=" + labels[i]);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID");
                }
                break;
                case "3":
                    System.out.println("Start farm ID (101-104)?");
                    try {
                        int i = BinarySearch.search(ids, Integer.parseInt(s.nextLine()));
                        if (i < 0) {
                            System.out.println("Not found");
                            break;
                        }
                        var result = Dijkstra.solve(roads, i);
                        LinkedList<Integer> path = new LinkedList<>();
                        for (int j = 3; j != - 1; j = result.parent()[j]) {
                            path.addFirst(ids[j]);
                        }
                        System.out.println("Route " + path + " distance=" + result.distance()[3] + " km");
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID");
                }
                break;
                case "4":
                    int[] value = new int[4];
                    for (int i = 0; i < 4; i++) {
                        value[i] = 100 - moisture[i];
                    }
                    System.out.println("Maximum irrigation benefit with 7 units: " + Knapsack.solve(new int[]{4, 3, 4, 2}, value, 7));
                    break;
                case "5":
                    for (int i = 0; i < 4; i++) {
                        System.out.println(ids[i] + " cluster " + labels[i]);
                    }
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
