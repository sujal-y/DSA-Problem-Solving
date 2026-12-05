package Strivers_Foundation.Step01_Basics;
import java.util.ArrayList;

public class Collectionstesting {
    public static void main(String[] args) {
        ArrayList<String> cart = new ArrayList<>();
        cart.add("lays");
        cart.add("coke");
        System.out.println(cart);
        cart.remove("coke");
        System.out.println(cart);

    }
}
