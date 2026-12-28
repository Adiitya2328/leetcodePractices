class Solution {
    public int numOfSubarrays(int[] nums, int k, int threshold) {
        int low = 0;
        int n = nums.length;
        int high = k - 1;
        int sum = 0;
        int count = 0;
        for (int i = low; i <= high; i++) {
            sum += nums[i];
        }
        int avg = sum/k;
        if(avg>=threshold){
            count++;
        }
        while (high < n-1) {
            sum-=nums[low];
            low++;
            high++;
            sum+=nums[high];
            avg=sum/k;
            if(avg>=threshold){
                count++;
            }
        }
        return count;
    }
}