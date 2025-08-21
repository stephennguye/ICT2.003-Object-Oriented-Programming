public class CartesianToPolar {
    public static void main(String[] args) {
        double x = Double.parseDouble(args[0]);
        double y = Double.parseDouble(args[1]);

        double r = Math.sqrt(x*x + y*y);
        double theta = Math.atan2(y, x); // in radians

        System.out.println("r = " + r);
        System.out.println("θ (radians) = " + theta);
        System.out.println("θ (degrees) = " + Math.toDegrees(theta));
    }
}
