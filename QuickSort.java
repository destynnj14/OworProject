// Partition around a pivot and sort the smaller partition recursively.
public class QuickSort {
    public static void sort(int[] a) {
        sort(a, 0, a.length - 1);
    }

    private static void sort(int[] a, int l, int r) {
        while (l < r) {
            int p = a[l + (r - l) / 2], i = l, j = r;
            while (i <= j) {
                while (a[i] < p) {
                    i++;
                }
                while (a[j]> p) {
                    j--;
                }
                if (i <= j) {
                    int t = a[i];
                    a[i++] = a[j];
                    a[j--] = t;
                }
            }
            if (j - l < r - i) {
                sort(a, l, j);
                l = i;
            } else {
                sort(a, i, r);
                r = j;
            }
        }
    }
}
