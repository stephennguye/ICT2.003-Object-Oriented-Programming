public class YIQtoRGB {
    public static void main(String[] args) {
        double Y = Double.parseDouble(args[0]); // 0–1
        double I = Double.parseDouble(args[1]); // -0.5957 to 0.5957
        double Q = Double.parseDouble(args[2]); // -0.5226 to 0.5226

        // Inverse transform
        double R = Y + 0.956*I + 0.621*Q;
        double G = Y - 0.272*I - 0.647*Q;
        double B = Y - 1.106*I + 1.703*Q;

        // Scale back to 0–255
        R = Math.max(0, Math.min(255, R*255));
        G = Math.max(0, Math.min(255, G*255));
        B = Math.max(0, Math.min(255, B*255));

        System.out.println("R = " + (int)R);
        System.out.println("G = " + (int)G);
        System.out.println("B = " + (int)B);
    }
}
