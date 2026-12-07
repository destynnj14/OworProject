import java.util.*;
// Check normal inputs and edge cases for each algorithm.
public class AlgorithmTests {
    static void check(String name, boolean ok) {
        if (!ok) {
            throw new AssertionError(name);
        }
        System.out.println("PASS: " + name);
    }

    public static void main(String[] args) {
        int[][] cases = {{3, 1, 2, 1}, {}, {-4}};
        for (int i = 0; i < 3; i++) {
            int[] a = cases[i].clone(), b = a.clone(), c = a.clone();
            Arrays.sort(c);
            MergeSort.sort(a);
            QuickSort.sort(b);
            check("MergeSort " + i, Arrays.equals(a, c));
            check("QuickSort " + i, Arrays.equals(b, c));
        }
        check("Binary found", BinarySearch.search(new int[]{1, 2, 3}, 2) == 1);
        check("Binary missing", BinarySearch.search(new int[]{1, 2}, 3) == - 1);
        check("Binary empty", BinarySearch.search(new int[0], 1) == - 1);
        check("Maximum mixed", MaximumSubarray.solve(new int[]{-2, 3, 4, -1}) == 7);
        check("Maximum negative", MaximumSubarray.solve(new int[]{-3, -1}) == - 1);
        check("Maximum empty", MaximumSubarray.solve(new int[0]) == 0);
        check("Activity normal", ActivitySelection.select(new int[][]{{0, 2}, {1, 3}, {2, 4}}) == 2);
        check("Activity empty", ActivitySelection.select(new int[0][]) == 0);
        check("Activity overlap", ActivitySelection.select(new int[][]{{0, 3}, {1, 2}}) == 1);
        check("Knapsack normal", Knapsack.solve(new int[]{2, 3}, new int[]{4, 5}, 5) == 9);
        check("Knapsack zero", Knapsack.solve(new int[]{2}, new int[]{4}, 0) == 0);
        check("Knapsack no reuse", Knapsack.solve(new int[]{2}, new int[]{4}, 4) == 4);
        for (int i = 0; i < 3; i++) {
            int[][] g = i == 0 ? new int[][]{{1}, {2}, {0}}: i == 1 ? new int[][]{{}, {}}: new int[][]{{0}};
            int expected = i == 0 ? 3: 1;
            check("BFS " + i, BFS.traverse(g, 0) == expected);
            check("DFS " + i, DFS.traverse(g, 0) == expected);
        }
        var g = List.of(List.of(new Dijkstra.Edge(1, 2), new Dijkstra.Edge(2, 9)), List.of(new Dijkstra.Edge(2, 3)), List.<Dijkstra.Edge> of(), List.<Dijkstra.Edge> of());
        var d = Dijkstra.solve(g, 0);
        check("Dijkstra shorter", d.distance()[2] == 5);
        check("Dijkstra unreachable", d.distance()[3] == Long.MAX_VALUE);
        check("Dijkstra source", d.distance()[0] == 0);
        var b = new BinarySearchTree();
        check("BST empty", !b.contains(2));
        b.insert(2);
        b.insert(1);
        b.insert(3);
        check("BST found", b.contains(1) && b.contains(3));
        check("BST missing", !b.contains(4));
        int[] l = KMeans.fit(new double[][]{{0}, {10}, {1}, {11}}, 2, 5);
        check("KMeans groups", l[0] == l[2] && l[1] == l[3] && l[0] != l[1]);
        check("KMeans singleton", KMeans.fit(new double[][]{{2}}, 1, 2)[0] == 0);
        check("KMeans one group", Arrays.equals(KMeans.fit(new double[][]{{0}, {9}}, 1, 2), new int[]{0, 0}));
        var m = new MultilayerPerceptron(2, 8);
        double[][] x = {{0, 0}, {0, 1}, {1, 0}, {1, 1}};
        m.train(x, new double[]{0, 1, 1, 1}, 5000, .5);
        check("MLP negative", m.predict(x[0])<.2);
        check("MLP positive", m.predict(x[1])>.8 && m.predict(x[2])>.8);
        check("MLP both", m.predict(x[3])>.8);
    }
}
