class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int low=0;
        HashMap<Character,Integer> map = new HashMap<>();
        int maxLen =0;
        for(int high=0;high<n;high++){
            char hiChar = s.charAt(high);
            map.put(hiChar,map.getOrDefault(hiChar,0)+1);
            int k = high-low+1;
            while(map.size()<k){
                char loChar = s.charAt(low);
                map.put(loChar,map.get(loChar)-1);
                if(map.get(loChar)==0){
                    map.remove(loChar);
                }
                low++;
                k = high-low+1;
            }
            int len = high-low+1;
            maxLen=Math.max(len,maxLen);
        }

        return maxLen;
    }
}