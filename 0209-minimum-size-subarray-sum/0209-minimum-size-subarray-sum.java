class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int low=0;
        int n = nums.length;
        int sum=0;
        int minLen = Integer.MAX_VALUE;
        for(int high=0;high<n;high++){
            sum+=nums[high];
            while(sum>=target){
                int len = high-low+1;
            minLen = Math.min(len,minLen);
                sum-=nums[low];
                low++;
            }
            
        }
        if(minLen == Integer.MAX_VALUE){
            return 0;
        }
        return minLen;
    }//for shortest window calulate inside the while loop and then shrink the window for longest window first shrink calculate outside the while loop 
}