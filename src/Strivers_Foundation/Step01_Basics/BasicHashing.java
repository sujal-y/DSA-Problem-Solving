package Strivers_Foundation.Step01_Basics;
import java.util.HashMap;
import java.util.Map;

/**
 * Problem: BasicHashing
 * Tracker: <a href="https://app.notion.com/p/37a8d63dcb458077bacefe1ff7431f7f?v=37a8d63dcb45800e9fae000ceedadda2&source=copy_link">Open DSA Dashboard</a>
 * Time: $O(better)$
 * Space: $O(more)$
 */
//hashing storing the data beforehand, preprocessing
public class BasicHashing {
    public static void frequency(int[] arr){
        HashMap<Integer, Integer> store = new HashMap<>();
        //          key - map
        //          number - frequency
        for (int i = 0; i < arr.length; i++) {
            if (store.containsKey(arr[i])) {
                store.put(arr[i],store.get(arr[i])+1 );
            }
            else {
                store.put(arr[i],1);
            }
        }
        System.out.println(store);

    }
    public static void highest_lowest_frequency(int[] arr){
        HashMap<Integer, Integer> store = new HashMap<>();
        //          key - map
        //          number - frequency
        for (int i = 0; i < arr.length; i++) {
            if (store.containsKey(arr[i])) {
                store.put(arr[i],store.get(arr[i])+1 );
            }
            else {
                store.put(arr[i],1);
            }
        }
        int max_ele=0 , max_freq=-1;
        int min_ele =0, min_freq=store.size();
        for (Map.Entry<Integer, Integer> entry : store.entrySet()) {
            int count = entry.getValue();
            int element = entry.getKey();

            if (count > max_freq) {
                max_ele = element;
                max_freq = count;
            }
            if (count < min_freq) {
                min_ele = element;
                min_freq = count;
            }
        }
        System.out.printf("highest frequency :- %d occurring %d%n", max_ele, max_freq);
        System.out.printf("lowest frequency :- %d occurring %d%n", min_ele, min_freq);
    }


    public static void main(String[] args){
        int[] array = {1,2,3,2,3,1,3,3,5};
        frequency(array);
        highest_lowest_frequency(array);
    }
}
