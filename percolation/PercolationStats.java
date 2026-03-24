package percolation;

import java.util.Random;

public class PercolationStats {
    private double[] x;

    // perform independent trials on an n-by-n grid
    public PercolationStats(int n, int trials) {
        if (n <= 0 || trials <= 0) {
            throw new IllegalArgumentException();
        }

        x = new double[trials];

        Random rand = new Random();

        for (int i = 0; i < trials; i++) {
            int sitesOpened = 0;
            Percolation percolation = new Percolation(n);

            while (!percolation.percolates()) {
                int row = rand.nextInt(1, n + 1);
                int col = rand.nextInt(1, n + 1);
                if (!percolation.isOpen(row, col)) {
                    sitesOpened++;
                }
                percolation.open(row, col);
            }

            x[i] = (double) sitesOpened / (n * n);
        }
    }

    // sample mean of percolation threshold
    public double mean() {
        double sum = 0.0;
        for (int i = 0; i < x.length; i++) {
            sum += x[i];
        }

        return sum / x.length;
    }

    // sample standard deviation of percolation threshold
    public double stddev() {
        double mean = mean();
        double sum = 0.0;
        for (int i = 0; i < x.length; i++) {
            sum += (x[i] - mean) * (x[i] - mean);
        }

        return Math.sqrt(sum / (x.length - 1));
    }

    // low endpoint of 95% confidence interval
    public double confidenceLo() {
        return mean() - (1.96 * stddev() / Math.sqrt(x.length));
    }

    // high endpoint of 95% confidence interval
    public double confidenceHi() {
        return mean() + (1.96 * stddev() / Math.sqrt(x.length));
    }

    public static void main(String[] args) {
        if (args.length != 2) {
            throw new IllegalArgumentException("Usage: PercolationStats <n> <trials>");
        }

        int n = Integer.valueOf(args[0]);
        int trials = Integer.valueOf(args[1]);

        PercolationStats stats = new PercolationStats(n, trials);
        System.out.println("mean                    = " + stats.mean());
        System.out.println("stddev                  = " + stats.stddev());
        System.out.println("confidence interval     = [" + stats.confidenceLo() + ", " + stats.confidenceHi() + "]");
    }
}