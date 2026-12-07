// Update capacities in reverse order so each item is used at most once.
public class Knapsack {
    public static int solve(int[] w, int[] v, int capacity) {
        int[] dp = new int[capacity + 1];
        for (int i = 0; i < w.length; i++) {
            for (int c = capacity; c >= w[i]; c--) {
                dp[c] = Math.max(dp[c], dp[c - w[i]] + v[i]);
            }
        }
        return dp[capacity];
    }
}
