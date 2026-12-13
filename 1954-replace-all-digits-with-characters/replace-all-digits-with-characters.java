class Solution {
    public String replaceDigits(String s) {
        String t ="";
        for(int i = 0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                t +=(char)(s.charAt(i-1) + s.charAt(i) - '0');
                continue;
            }
            t += s.charAt(i);
        }
        return t;
    }
}