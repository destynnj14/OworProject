import java.util.*;
// Choose compatible activities in order of finishing time.
public class ActivitySelection {
    public static int select(int[][] a) {
        Arrays.sort(a, Comparator.comparingInt(x -> x[1]));
        int end = Integer.MIN_VALUE, count = 0;
        for (int[] x: a) {
            if (x[0] >= end) {
                count++;
                end = x[1];
            }
        }
        return count;
    }
}
