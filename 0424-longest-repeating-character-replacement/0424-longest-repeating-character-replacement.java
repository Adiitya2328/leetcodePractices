class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int low=0;
        int maxLen = Integer.MIN_VALUE;
        int maxFreq =0;
        int[] freq = new int[26];
        for(int high =0;high<n;high++){
            char ch = s.charAt(high);
            freq[ch-'A']++;
            maxFreq = Math.max(maxFreq,freq[ch-'A']);
            while((high-low+1)-maxFreq >k){
                char loChar = s.charAt(low);
                freq[loChar-'A']--;
                low++;
            }
            int len = high-low+1;
            maxLen = Math.max(maxLen,len);
        }
        return maxLen;
    }
}