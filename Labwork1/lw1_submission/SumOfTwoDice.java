public class SumOfTwoDice {
    public static void main(String[] args) {
        int die1 = 1 + (int) (6 * Math.random());
        int die2 = 1 + (int) (6 * Math.random());
        int sum = die1 + die2;
        System.out.println("Die 1: " + die1);
        System.out.println("Die 2: " + die2);
        System.out.println("Sum = " + sum);
    }
}
