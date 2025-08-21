package Labwork4.lw4_submission;

public class ShapeTestDrive {
    public static void main(String[] args) {
        Object.Point point = new Object().new Point(1, 2);
        Object.Circle circle = new Object().new Circle(1, 2, 3);
        Object.Cylinder cylinder = new Object().new Cylinder(1, 2, 3, 4);
        System.out.println("Point: " + point.getName() + ", area: " + point.calArea() + ", volume: " + point.calVolume());
        System.out.println("Circle: " + circle.getName() + ", area: " + circle.calArea() + ", volume: " + circle.calVolume());
        System.out.println("Cylinder: " + cylinder.getName() + ", area: " + cylinder.calArea() + ", volume: " + cylinder.calVolume());
    }
}