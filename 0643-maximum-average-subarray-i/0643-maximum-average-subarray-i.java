class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum =0;
        double avg=0;
        double maxAVG =Integer.MAX_VALUE;
        int low =0;
        int high =k-1;
        for(int i=low;i<=high;i++){
                sum+=nums[i];
                
            }
        int maxsum = sum;
        while(high<nums.length-1){
            sum=sum-nums[low];
            
           
            low++;
            high++;
            sum=sum+nums[high];
            maxsum = Math.max(maxsum,sum);
        }
        return (double) maxsum/k;
    }
}