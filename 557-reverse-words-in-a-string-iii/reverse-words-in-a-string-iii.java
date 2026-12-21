class Solution {
    public String reverseWords(String s) {
        StringBuilder sb = new StringBuilder();
        String [] s1 = s.trim().split("\\s+");
        for(int i = s1.length-1;i >= 0;i--){
            sb.append(s1[i]);
            if(i!=0) sb.append(" ");
        }
        sb.reverse();
        return sb.toString();
    }
}