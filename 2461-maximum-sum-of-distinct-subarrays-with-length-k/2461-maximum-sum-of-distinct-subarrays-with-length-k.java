class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int n =nums.length;
        int low=0;
        int high=k-1;
        long sum=0;
        long maxSum = 0;
        //first take input sum of first window and add each element to the map
        for(int i =low;i<=high;i++){
            sum+=nums[i];
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        //check each of them are distinct or not 
        if(map.size()==k){
            maxSum = Math.max(sum,maxSum);
        }
        while(high<n-1){
            sum-=nums[low];//remove the low from the sum and map
            map.put(nums[low], map.get(nums[low]) - 1);
            if (map.get(nums[low]) == 0) {
                map.remove(nums[low]);
            }
            low++;
            high++;
            sum+=nums[high];//add the high in sum and map 
            map.put(nums[high],map.getOrDefault(nums[high],0)+1);
            if(map.size()==k){//update the max
                maxSum = Math.max(maxSum,sum);
            }
            
        }
        return maxSum;

    }
}