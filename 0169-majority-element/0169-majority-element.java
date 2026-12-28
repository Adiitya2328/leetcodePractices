class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        int count = 0;//set count and candidate 
        int candidate =-1;
        for(int i =0;i<n;i++){
            if(count ==0){//make the first element candidate when count =0
                candidate = nums[i];
                count++;
            }else if(nums[i]==candidate){
                count++;//increase frequency 
            }else{
                count--;//decrease if not found 
            }
        }
        int count2 =0;
        for(int i =0;i<n;i++){//calculate the frequency of the candidate
            if(nums[i]==candidate){
                count2++;
            }
        }

        if(count2>n/2){
            return candidate;
        }
        return -1;
    }
}