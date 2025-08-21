public class CastDivision {
    public static void main(String[] args) {
        double x = (double) (3 / 5);
        System.out.println("(double) (3/5) = " + x);

        // correct ways:
        double a = (double)3 / 5;
        double b = 3 / 5.0;
        System.out.println("(double)3 / 5 = " + a);
        System.out.println("3 / 5.0 = " + b);
    }
}
