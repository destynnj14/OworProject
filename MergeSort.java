// Split the array into smaller ranges, then merge the sorted halves.
public class MergeSort {
    public static void sort(int[] a) {
        sort(a, new int[a.length], 0, a.length);
    }

    private static void sort(int[] a, int[] b, int l, int r) {
        if (r - l < 2) {
            return;
        }
        int m = (l + r) / 2;
        sort(a, b, l, m);
        sort(a, b, m, r);
        int i = l, j = m;
        for (int k = l; k < r; k++) {
            b[k] = j == r || (i < m && a[i] <= a[j]) ? a[i++]: a[j++];
        }
        System.arraycopy(b, l, a, l, r - l);
    }
}
