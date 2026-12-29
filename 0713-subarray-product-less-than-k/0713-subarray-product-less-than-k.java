class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        long product =1;
        int count =0;
        int n = nums.length;
        int low =0;
        if(k<=1) return 0;
        for(int high = 0;high<n;high++){
            product*=nums[high];
            while(product>=k){
                product/=nums[low];
                low++;
            }
            if(product<k){
                count+=high-low+1;
            }
        }
        return count;
    }
}