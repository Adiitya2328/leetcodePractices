class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        ArrayList<Integer> ans = new ArrayList<>();
        int low=0;
        int n1 = s.length();
        int n2 = p.length();
        int[] freq1 = new int[26];
        int[] freq2 = new int[26];
        for(int i=0;i<n2;i++){
            char ch = p.charAt(i);
            freq1[ch-'a']++;
        }
        for(int high=0;high<n1;high++){
            char hiCh = s.charAt(high);
            freq2[hiCh-'a']++;
            if(high-low+1>n2){
                char loCh = s.charAt(low);
                freq2[loCh-'a']--;
                low++;
            }
            if(high-low+1 == n2){
                if(Arrays.equals(freq1,freq2)){
                    ans.add(low);
                }
            }
        }
        return ans;
    }
}