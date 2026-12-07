import java.util.*;
// Visit reachable vertices using a queue.
public class BFS {
    public static int traverse(int[][] g, int start) {
        boolean[] seen = new boolean[g.length];
        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.add(start);
        seen[start] = true;
        int count = 0;
        while (!q.isEmpty()) {
            int u = q.remove();
            count++;
            for (int v: g[u]) {
                if (!seen[v]) {
                    seen[v] = true;
                    q.add(v);
                }
            }
        }
        return count;
    }
}
