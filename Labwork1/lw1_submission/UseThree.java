public class UseThree {
    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: java UseThree name1 name2 name3");
            return;
        }
        String a = args[0];
        String b = args[1];
        String c = args[2];
        System.out.println("Hi " + c + ", " + b + ", and " + a + ".");
    }
}
