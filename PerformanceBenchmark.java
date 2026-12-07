import java.util.*;
// Measure execution time after warm-up trials.
public class PerformanceBenchmark {
    static volatile long sink;
    static Random r = new Random(42);
    static int[] data(int n) {
        return r.ints(n, -1000000, 1000000).toArray();
    }

    static void measure(String name, int n, int variant, java.util.function.Supplier<Runnable> setup) {
        for (int t = -2; t < 5; t++) {
            Runnable job = setup.get();
            long s = System.nanoTime();
            job.run();
            long elapsed = System.nanoTime() - s;
            if (t >= 0) {
                System.out.printf("%s,%d,%d,%d,%d%n", name, n, variant, t + 1, elapsed);
            }
        }
    }

    static int[][] graph(int n) {
        int[][] g = new int[n][];
        for (int i = 0; i < n; i++) {
            g[i] = new int[]{(i + 1) % n, (i + 7) % n};
        }
        return g;
    }

    static List<List<Dijkstra.Edge>> weighted(int n) {
        List<List<Dijkstra.Edge>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            g.add(List.of(new Dijkstra.Edge((i + 1) % n, 1), new Dijkstra.Edge((i + 7) % n, 3)));
        }
        return g;
    }

    public static void main(String[] args) {
        System.out.println("algorithm,n,variant,trial,ns");
        for (int n: new int[]{100, 1000, 10000, 100000, 1000000}) {
            measure("MergeSort", n, 0, () -> {
                int[] a = data(n);
                return() -> {
                    MergeSort.sort(a);
                    sink = a[0];
                };
            });
            measure("QuickSort", n, 0, () -> {
                int[] a = data(n);
                return() -> {
                    QuickSort.sort(a);
                    sink = a[0];
                };
            });
            measure("BinarySearch", n, 0, () -> {
                int[] a = new int[n];
                for (int i = 0; i < n; i++) {
                    a[i] = i;
                }
                return() -> {
                    long z = 0;
                    for (int i = 0; i < 1000; i++) {
                        z += BinarySearch.search(a, (i * 7919) % n);
                    }
                    sink = z;
                };
            });
            measure("MaximumSubarray", n, 0, () -> {
                int[] a = data(n);
                return() -> sink = MaximumSubarray.solve(a);
            });
            measure("BST", n, 0, () -> {
                int[] a = data(n);
                return() -> {
                    BinarySearchTree b = new BinarySearchTree();
                    for (int x: a) {
                        b.insert(x);
                    }
                    sink = b.contains(a[0]) ? 1: 0;
                };
            });
            if (n <= 100000) {
                measure("ActivitySelection", n, 0, () -> {
                    int[][] a = new int[n][2];
                    for (int i = 0; i < n; i++) {
                        a[i][0] = r.nextInt(n);
                        a[i][1] = a[i][0] + 1 + r.nextInt(10);
                    }
                    return() -> sink = ActivitySelection.select(a);
                });
                measure("Knapsack", n, 100, () -> {
                    int[] w = new int[n], v = new int[n];
                    Arrays.fill(w, 3);
                    Arrays.fill(v, 5);
                    return() -> sink = Knapsack.solve(w, v, 100);
                });
                int[][] g = graph(n);
                measure("BFS", n, 2, () -> () -> sink = BFS.traverse(g, 0));
                measure("DFS", n, 2, () -> () -> sink = DFS.traverse(g, 0));
                var wg = weighted(n);
                measure("Dijkstra", n, 2, () -> () -> sink = Dijkstra.solve(wg, 0).distance()[n - 1]);
                measure("KMeans", n, 10, () -> {
                    double[][] x = new double[n][2];
                    for (double[] a: x) {
                        a[0] = r.nextDouble();
                        a[1] = r.nextDouble();
                    }
                    return() -> sink = KMeans.fit(x, 3, 10)[0];
                });
            }
            if (n <= 10000) {
                for (int h: new int[]{4, 8}) {
                    for (int epochs: new int[]{5, 10}) {
                        measure("MLP", n, h * 100 + epochs, () -> {
                            double[][] x = new double[n][2];
                            double[] y = new double[n];
                            for (int i = 0; i < n; i++) {
                                x[i][0] = r.nextDouble();
                                x[i][1] = r.nextDouble();
                                y[i] = x[i][0] + x[i][1]> 1 ? 1: 0;
                            }
                            var m = new MultilayerPerceptron(2, h);
                            return() -> {
                                m.train(x, y, epochs, .1);
                                sink = (long)(m.predict(x[0]) * 1000);
                            };
                        });
                    }
                }
            }
        }
    }
}
