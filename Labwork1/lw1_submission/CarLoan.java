public class CarLoan {
    public static void main(String[] args) {
        double P = Double.parseDouble(args[0]); // principal
        int Y = Integer.parseInt(args[1]);     // years
        double R = Double.parseDouble(args[2]); // annual interest rate %

        int n = 12 * Y;
        double r = (R / 100.0) / 12.0;

        double payment = (P * r) / (1 - Math.pow(1 + r, -n));
        System.out.println("Monthly payment = " + payment);
    }
}
