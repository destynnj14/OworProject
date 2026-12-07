import java.util.*;
// Use a priority queue to explore the shortest known distances.
public class Dijkstra {
    public record Edge(int to, int weight) {
    }

    public record Result(long[] distance, int[] parent) {
    }

    public static Result solve(List<List<Edge>> g, int start) {
        long[] d = new long[g.size()];
        int[] p = new int[g.size()];
        Arrays.fill(d, Long.MAX_VALUE);
        Arrays.fill(p, -1);
        d[start] = 0;
        PriorityQueue<long[]> q = new PriorityQueue<>(Comparator.comparingLong(x -> x[1]));
        q.add(new long[]{start, 0});
        while (!q.isEmpty()) {
            long[] x = q.remove();
            int u = (int) x[0];
            if (x[1] != d[u]) {
                continue;
            }
            for (Edge e: g.get(u)) {
                if (e.weight()<0) {
                    throw new IllegalArgumentException("negative edge");
                }
                long z = d[u] + e.weight();
                if (z < d[e.to()]) {
                    d[e.to()] = z;
                    p[e.to()] = u;
                    q.add(new long[]{e.to(), z});
                }
            }
        }
        return new Result(d, p);
    }
}
