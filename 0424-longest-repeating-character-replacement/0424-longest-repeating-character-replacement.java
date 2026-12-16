class Solution {
    public int characterReplacement(String s, int k) {
        int left=0;
        int right=0;
        int freq[]= new int[26];
        int len=0;
        int max=0;
        while(right<s.length()){
            freq[s.charAt(right)-'A']++;
            max=Math.max(max,freq[s.charAt(right)-'A']);
            int cl=right-left+1;
            if(cl-max>k){
                freq[s.charAt(left)-'A']--;
                left++;
            }
            right++;
            len=Math.max(len,right-left);
        }
        return len;
    }
}