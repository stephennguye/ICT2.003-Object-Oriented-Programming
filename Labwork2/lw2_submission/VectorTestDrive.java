package Labwork2.lw2_submission;

public class VectorTestDrive {
    public static void main(String[] args) {
        Vector v1 = new Vector(2, 3);
        Vector v2 = new Vector(4, 1);

        System.out.println("Vector v1 = " + v1);
        System.out.println("Vector v2 = " + v2);

        System.out.println("v1 + v2 = " + v1.add(v2));
        System.out.println("v1 - v2 = " + v1.subtract(v2));
        System.out.println("v1 • v2 = " + v1.multiply(v2));
    }
}
