package Leetcode;
//4. Median of Two Sorted Arrays
//Given two sorted arrays nums1 and nums2 of size m and n
// respectively, return the median of the two sorted arrays.
public class MedianOf2SortedArray {
    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int [] result = new int[nums1.length+ nums2.length];

        int j=0 , k=0;
        for (int i = 0; i < nums1.length+ nums2.length; i++) {
            if (k >= nums2.length || (j < nums1.length && nums1[j] <= nums2[k])) {
                result[i] = nums1[j++];
            } else {
                result[i] = nums2[k++];
            }

        }
        //sorted array
        if((result.length%2) !=0){
            return result[(result.length/2)];
        }
        else{
            int index = result.length/2;
            return (double) (result[index] + result[index -1 ]) /2;
        }
    }
    public static double findMedianSortedArrays_OPTIMISED(int[] nums1, int[] nums2) {

        int j=0 , k=0;

        if(((nums1.length+ nums2.length)%2) !=0){//odd case

            int [] result = new int[((nums1.length+ nums2.length)/2)+1];

            for (int i = 0; i < ((nums1.length+ nums2.length)/2)+1; i++) {
                if (k >= nums2.length || (j < nums1.length && nums1[j] <= nums2[k])) {
                    result[i] = nums1[j++];
                } else {
                    result[i] = nums2[k++];
                }

            }
            return result[(result.length-1)];
        }
        else{
            int [] result = new int[((nums1.length+ nums2.length)/2)+1];
            //sorting
            for (int i = 0; i < ((nums1.length+ nums2.length)/2)+1; i++) {
                if (k >= nums2.length || (j < nums1.length && nums1[j] <= nums2[k])) {
                    result[i] = nums1[j++];
                } else {
                    result[i] = nums2[k++];
                }

            }
            int index = result.length;
            return (double) (result[index-1] + result[index-2])/2;
        }

    }
    public static void main(String[] args){
//        int[] a = {1,2};
//        int[] b = {3,4};

        int[] a = {1,3};
        int[] b = {2};

        System.out.println(findMedianSortedArrays(a,b));
        System.out.println(findMedianSortedArrays_OPTIMISED(a,b));
    }
}
