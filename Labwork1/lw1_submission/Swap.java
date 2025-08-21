public class Swap {
    public static void main(String[] args) {
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);

        System.out.println("Before: a = " + a + ", b = " + b);

        a = a + b;
        System.out.println("a = " + a + ", b = " + b);

        b = a - b;
        System.out.println("a = " + a + ", b = " + b);

        a = a - b;
        System.out.println("After: a = " + a + ", b = " + b);
    }
}
