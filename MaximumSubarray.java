// Compare the best left, right, and crossing subarrays.
public class MaximumSubarray {
    public static long solve(int[] a) {
        return a.length == 0 ? 0: solve(a, 0, a.length - 1);
    }

    private static long solve(int[] a, int l, int r) {
        if (l == r) {
            return a[l];
        }
        int m = (l + r) / 2;
        long s = 0, x = Long.MIN_VALUE, y = x;
        for (int i = m; i >= l; i--) {
            s += a[i];
            x = Math.max(x, s);
        }
        s = 0;
        for (int i = m + 1; i <= r; i++) {
            s += a[i];
            y = Math.max(y, s);
        }
        return Math.max(x + y, Math.max(solve(a, l, m), solve(a, m + 1, r)));
    }
}
