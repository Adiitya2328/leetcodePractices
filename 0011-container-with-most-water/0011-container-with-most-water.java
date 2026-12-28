class Solution {
    public int maxArea(int[] height) {
        int l =0;
        int r =height.length-1;
        int max = Integer.MIN_VALUE;
        while(l<r){
            int volume = Math.min(height[l],height[r])*(r-l);
            max = Math.max(volume,max);
            if(height[l]>height[r]){
                r--;
            }else{
                l++;
            }
        }
        return max;
    }
}