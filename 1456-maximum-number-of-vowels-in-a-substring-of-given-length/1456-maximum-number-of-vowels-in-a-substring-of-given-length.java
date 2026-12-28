class Solution {
    public int maxVowels(String s, int k) {
        int n =s.length();
        int low=0;
        int high=k-1;
        int max = Integer.MIN_VALUE;
        int count=0;
        for(int i=low;i<=high;i++){
            char ch = s.charAt(i);
            if(ch=='a' ||ch=='e' ||ch=='i' ||ch=='o' ||ch=='u'){
                count++;
            }
        }
         max = count;
        while(high<s.length()-1){
            char lowChar = s.charAt(low);
            if(lowChar=='a'||lowChar=='e'||lowChar=='i'||lowChar=='o'||lowChar=='u'){
                count--;
            }
            low++;
            high++;
            char hiChar = s.charAt(high);
            if(hiChar=='a'||hiChar=='e'||hiChar=='i'||hiChar=='o'||hiChar=='u'){
                count++;
            }

            max = Math.max(max,count);

        }
        return max;
    }
}