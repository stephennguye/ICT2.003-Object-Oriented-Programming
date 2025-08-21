public class RGBtoYIQ {
    public static void main(String[] args) {
        int R = Integer.parseInt(args[0]);
        int G = Integer.parseInt(args[1]);
        int B = Integer.parseInt(args[2]);

        double Y = 0.299*R + 0.587*G + 0.114*B;
        double I = 0.596*R - 0.274*G - 0.322*B;
        double Q = 0.211*R - 0.523*G + 0.312*B;

        // Normalize Y to [0,1]
        Y = Y / 255.0;

        System.out.println("Y = " + Y);
        System.out.println("I = " + I/255.0);
        System.out.println("Q = " + Q/255.0);
    }
}
