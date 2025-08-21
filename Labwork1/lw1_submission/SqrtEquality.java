public class SqrtEquality {
    public static void main(String[] args) {
        double a = Math.sqrt(2);
        double prod = a * a;
        System.out.println("sqrt(2) = " + a);
        System.out.println("sqrt(2)*sqrt(2) = " + prod);
        System.out.println("(sqrt(2)*sqrt(2) == 2) ? " + (prod == 2.0));
        // Show difference
        System.out.println("Difference prod - 2 = " + (prod - 2.0));
    }
}
