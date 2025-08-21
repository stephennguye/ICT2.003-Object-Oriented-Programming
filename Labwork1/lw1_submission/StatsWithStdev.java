public class StatsWithStdev {
    public static void main(String[] args) {
        int n = args.length;
        double[] values = new double[n];
        double sum = 0;

        for (int i = 0; i < n; i++) {
            values[i] = Double.parseDouble(args[i]);
            sum += values[i];
        }
        double mean = sum / n;

        double sqDiff = 0;
        for (double v : values) {
            sqDiff += (v - mean) * (v - mean);
        }
        double stdev = Math.sqrt(sqDiff / (n - 1));

        System.out.println("Mean = " + mean);
        System.out.println("StdDev = " + stdev);
    }
}
