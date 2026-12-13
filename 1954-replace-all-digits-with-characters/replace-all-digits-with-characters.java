class Solution {
    public String replaceDigits(String s1) {
        char [] s = s1.toCharArray();
        for(int i = 1;i< s.length;i+=2){
            s[i] = (char)(s[i-1]+s[i] - '0');
        }
        return new String(s);
    }
}