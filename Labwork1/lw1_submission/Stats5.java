public class Stats5 {
    public static void main(String[] args) {
        double[] values = new double[5];
        double sum = 0;
        double min = 1.0;
        double max = 0.0;

        for (int i = 0; i < 5; i++) {
            values[i] = Math.random();
            sum += values[i];
            min = Math.min(min, values[i]);
            max = Math.max(max, values[i]);
        }

        System.out.println("Values:");
        for (double v : values) {
            System.out.println(v);
        }
        System.out.println("Average = " + (sum / 5));
        System.out.println("Min = " + min);
        System.out.println("Max = " + max);
    }
}
