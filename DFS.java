import java.util.*;
// Visit reachable vertices using a stack.
public class DFS {
    public static int traverse(int[][] g, int start) {
        boolean[] seen = new boolean[g.length];
        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.push(start);
        seen[start] = true;
        int count = 0;
        while (!q.isEmpty()) {
            int u = q.pop();
            count++;
            for (int v: g[u]) {
                if (!seen[v]) {
                    seen[v] = true;
                    q.push(v);
                }
            }
        }
        return count;
    }
}
