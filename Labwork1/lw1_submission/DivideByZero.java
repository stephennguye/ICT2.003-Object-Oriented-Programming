public class DivideByZero {
    public static void main(String[] args) {
        // Integer division by zero -> exception
        try {
            int a = 17 / 0;
            System.out.println(a);
        } catch (Exception e) {
            System.out.println("int division by zero -> Exception: " + e);
        }

        try {
            int b = 17 % 0;
            System.out.println(b);
        } catch (Exception e) {
            System.out.println("int modulus by zero -> Exception: " + e);
        }

        // Double division by zero
        double c = 17.0 / 0.0;
        double d = 17.0 % 0.0;

        System.out.println("17.0 / 0.0 = " + c);
        System.out.println("17.0 % 0.0 = " + d);
    }
}
