class Solution {
    public int lengthOfLongestSubstring(String s) {
        int len = 0;
        int r=0,l=0;
        int [] hash = new int[255];
        for(int i = 0;i<255;i++){
            hash[i] = -1;
        }
        while(r<s.length()){
            if(hash[s.charAt(r)] != -1 && hash[s.charAt(r)] >=l){
                l = hash[s.charAt(r)]+1;
            }
            hash[s.charAt(r)] = r;
            len = Math.max(len,r-l+1);
            r++;
        }
        return len;
    }
}