class Solution {
    public int maxArea(int[] height) {
        int l =0;//two pointers approach to solve the question 
        int r = height.length-1;
        int max_area = Integer.MIN_VALUE;
        while(l<r){
            //calculate area at each l and r 
            int area = (r-l)*Math.min(height[l],height[r]);
            max_area = Math.max(max_area,area);//store the max area 
            if(height[l]>height[r]){
                r--;
            }//move l and r accordingly 
            else{
                l++;
            }
        }
        return max_area;
    }
}