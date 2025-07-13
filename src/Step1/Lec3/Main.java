package Step1.Lec3;

import java.util.ArrayList;

public class Main {
    public static void main() {
        ArrayList<String> cart = new ArrayList<>();
        cart.add("lays");
        cart.add("coke");
        System.out.println(cart);
        cart.remove("coke");
        System.out.println(cart);

    }
}
