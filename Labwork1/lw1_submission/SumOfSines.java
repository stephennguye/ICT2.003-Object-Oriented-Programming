public class SumOfSines {
    public static void main(String[] args) {
        double tDegrees = Double.parseDouble(args[0]);
        double t = Math.toRadians(tDegrees);
        double value = Math.sin(2 * t) + Math.sin(3 * t);
        System.out.println(value);
    }
}
