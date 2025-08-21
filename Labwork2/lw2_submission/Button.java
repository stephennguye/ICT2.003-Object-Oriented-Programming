package Labwork2.lw2_submission;

public class Button {
    private String color;
    private String label;
    private boolean pressed;

    public void setColor(String color) {
        this.color = color;
        System.out.println("Button color set to " + color);
    }

    public void setLabel(String label) {
        this.label = label;
        System.out.println("Button label set to " + label);
    }

    public void dePress() {
        pressed = true;
        System.out.println("Button " + label + " is pressed.");
    }

    public void unDepress() {
        pressed = false;
        System.out.println("Button " + label + " is released.");
    }
}
