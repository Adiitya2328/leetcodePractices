class Solution {
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        int low =0;
        int max = Integer.MIN_VALUE;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int high=0;high<n;high++){
            int hiNum = fruits[high];
            map.put(hiNum,map.getOrDefault(hiNum,0)+1);
            while(map.size()>2){
                int loNum = fruits[low];
                map.put(loNum, map.get(loNum)-1);
                if(map.get(loNum)==0){
                    map.remove(loNum);
                }
                low++;
            }
            int len = high-low+1;
            max = Math.max(max,len);
        }
        return max;
    }
}