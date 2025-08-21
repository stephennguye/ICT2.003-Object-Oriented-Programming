package Labwork2.lw2_submission;

import java.util.ArrayList;

public class ShoppingCart {
    private ArrayList<String> items = new ArrayList<>();

    public void addToCart(String item) {
        items.add(item);
        System.out.println(item + " added to cart.");
    }

    public void removeFromCart(String item) {
        if (items.remove(item)) {
            System.out.println(item + " removed from cart.");
        } else {
            System.out.println(item + " not found in cart.");
        }
    }

    public void checkOut() {
        System.out.println("Checking out. Items: " + items);
        items.clear();
    }
}
