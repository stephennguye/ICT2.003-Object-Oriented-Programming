package Labwork2.lw2_submission;

public class CowTestDrive {
    public static void main(String[] args) {
        Cow cow = new Cow();
        cow.setName("Bessie");
        cow.setBreed("Holstein");
        cow.setAge(4);

        System.out.println("Cow Info: " + cow.getName() + ", " + cow.getBreed() + ", age " + cow.getAge());
        cow.moo();
    }
}
