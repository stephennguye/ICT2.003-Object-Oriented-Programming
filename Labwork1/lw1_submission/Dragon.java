public class Dragon {
    // Recursive function to generate dragon curve
    public static String dragon(int n) {
        if (n == 0) return "F";
        String prev = dragon(n - 1);
        String rev = reverseAndSwap(prev);
        return prev + "L" + rev;
    }

    // Reverse and swap L <-> R
    private static String reverseAndSwap(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = s.length() - 1; i >= 0; i--) {
            char c = s.charAt(i);
            if (c == 'L') sb.append('R');
            else if (c == 'R') sb.append('L');
            else sb.append(c);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        for (int n = 0; n <= 5; n++) {
            System.out.println("Order " + n + ": " + dragon(n));
        }
    }
}
