import java.util.Random;
// Train a network using forward predictions and backpropagation.
public class MultilayerPerceptron {
    double[][] w;
    double[] b, v;
    double out;
    public MultilayerPerceptron(int inputs, int hidden) {
        Random r = new Random(42);
        w = new double[hidden][inputs];
        b = new double[hidden];
        v = new double[hidden];
        for (int j = 0; j < hidden; j++) {
            v[j] = r.nextDouble() - .5;
            for (int i = 0; i < inputs; i++) {
                w[j][i] = r.nextDouble() - .5;
            }
        }
    }

    static double sigmoid(double z) {
        return 1 / (1 + Math.exp(-z));
    }

    double[] hidden(double[] x) {
        double[] h = new double[b.length];
        for (int j = 0; j < h.length; j++) {
            double z = b[j];
            for (int i = 0; i < x.length; i++) {
                z += w[j][i] * x[i];
            }
            h[j] = sigmoid(z);
        }
        return h;
    }

    double output(double[] h) {
        double z = out;
        for (int j = 0; j < h.length; j++) {
            z += v[j] * h[j];
        }
        return sigmoid(z);
    }

    public double predict(double[] x) {
        return output(hidden(x));
    }

    public void train(double[][] x, double[] y, int epochs, double rate) {
        for (int e = 0; e < epochs; e++) {
            for (int n = 0; n < x.length; n++) {
                double[] h = hidden(x[n]);
                double p = output(h), delta = (y[n] - p) * p * (1 - p);
                for (int j = 0; j < h.length; j++) {
                    double dh = delta * v[j] * h[j] * (1 - h[j]);
                    for (int i = 0; i < x[n].length; i++) {
                        w[j][i] += rate * dh * x[n][i];
                    }
                    b[j] += rate * dh;
                    v[j] += rate * delta * h[j];
                }
                out += rate * delta;
            }
        }
    }
}
