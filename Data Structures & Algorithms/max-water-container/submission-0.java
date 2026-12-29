class Solution {
    //Two pointer approach
    //calculates the volume and sends it back
    public static int vol(int[] heights, int front, int end) {
        int width = end - front;
        int height = Math.min(heights[front], heights[end]);
        return width * height;
    }
    public int maxArea(int[] heights) {
        int front=0,end=heights.length-1;
        int highest_water=0;
        int cvol;
        while(front<end){
            cvol = vol(heights,front,end);
            //updates the max vol
            if(cvol>highest_water){
                highest_water=cvol;
            }
            //changes the pointer which is smaller than the other
            if(heights[front]<heights[end]){
                front++;
            }
            else{
                end--;
            }
        }
        return highest_water;

    }
}
