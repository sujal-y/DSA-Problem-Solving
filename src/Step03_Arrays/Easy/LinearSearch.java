package Step03_Arrays.Easy;

public class LinearSearch {
    public static int linearSearch(int[] nums, int key){
        int found_index =-1;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] == key){
                found_index = i;
                break;
            }
        }
        return found_index;
    }
    public static void main(String[] args){

        int nums[] = {0,1,0,3,12};
        System.out.println("found it at index "+ linearSearch(nums,3));

    }
}
