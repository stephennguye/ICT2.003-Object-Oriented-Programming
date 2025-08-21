public class Trig {
    public static void main(String[] args) {
        // Demonstrate trig functions and conversions
        double deg = 30.0;
        double rad = Math.toRadians(deg);

        System.out.println("Angle: " + deg + " degrees = " + rad + " radians");
        System.out.println("sin(" + deg + ") = " + Math.sin(rad));
        System.out.println("cos(" + deg + ") = " + Math.cos(rad));
        System.out.println("tan(" + deg + ") = " + Math.tan(rad));

        // Some inverse trig examples
        double x = 0.5;
        System.out.println("asin(" + x + ") in radians = " + Math.asin(x));
        System.out.println("asin(" + x + ") in degrees = " + Math.toDegrees(Math.asin(x)));

        // Show relationships: sin^2 + cos^2
        double s = Math.sin(rad), c = Math.cos(rad);
        System.out.println("sin^2 + cos^2 = " + (s*s + c*c));
    }
}
