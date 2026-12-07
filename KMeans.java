// Assign observations to clusters and update their centers.
public class KMeans {
    public static int[] fit(double[][] x, int k, int iterations) {
        if (k < 1 || k> x.length) {
            throw new IllegalArgumentException();
        }
        int d = x[0].length;
        double[][] c = new double[k][d];
        for (int j = 0; j < k; j++) {
            c[j] = x[j].clone();
        }
        int[] labels = new int[x.length];
        for (int t = 0; t < iterations; t++) {
            double[][] sums = new double[k][d];
            int[] count = new int[k];
            for (int i = 0; i < x.length; i++) {
                double best = Double.POSITIVE_INFINITY;
                int b = 0;
                for (int j = 0; j < k; j++) {
                    double z = 0;
                    for (int f = 0; f < d; f++) {
                        double delta = x[i][f] - c[j][f];
                        z += delta * delta;
                    }
                    if (z < best) {
                        best = z;
                        b = j;
                    }
                }
                labels[i] = b;
                count[b]++;
                for (int f = 0; f < d; f++) {
                    sums[b][f] += x[i][f];
                }
            }
            for (int j = 0; j < k; j++) {
                if (count[j]> 0) {
                    for (int f = 0; f < d; f++) {
                        c[j][f] = sums[j][f] / count[j];
                    }
                }
            }
        }
        return labels;
    }
}
