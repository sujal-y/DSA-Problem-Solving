package Step1.Lec3;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class main {
    public static void main(String[] args) {
        ArrayList<String> cart = new ArrayList<>();
        cart.add("lays");
        cart.add("coke");
        System.out.println(cart);
        cart.remove("coke");
        System.out.println(cart);

    }
}
