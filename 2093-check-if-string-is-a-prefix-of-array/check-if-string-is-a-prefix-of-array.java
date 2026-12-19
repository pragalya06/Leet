class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String t = "";
        int c = 0;
        for(int i = 0;i<words.length;i++){
            t+=words[i];
            if(t.equals(s)) c = 1;
        }
        if(c == 1) return true;
        return false;
    }
}