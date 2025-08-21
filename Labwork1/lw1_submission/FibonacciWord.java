public class FibonacciWord {
    public static String fibWord(int n) {
        if (n == 0) return "a";
        if (n == 1) return "b";
        return fibWord(n-1) + fibWord(n-2);
    }

    public static void main(String[] args) {
        for (int i = 0; i <= 10; i++) {
            System.out.println("f(" + i + ") = " + fibWord(i));
        }
    }
}
