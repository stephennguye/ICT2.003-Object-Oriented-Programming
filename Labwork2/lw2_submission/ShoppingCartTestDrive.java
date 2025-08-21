package Labwork2.lw2_submission;

public class ShoppingCartTestDrive {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        cart.addToCart("Apple");
        cart.addToCart("Banana");
        cart.removeFromCart("Apple");
        cart.checkOut();
    }
}
