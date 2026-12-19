class Solution {
    public int[] minOperations(String boxes) {
        int [] arr = new int [boxes.length()]; 
        int [] p = new int [boxes.length()]; 
        int [] s = new int [boxes.length()];
        int n = boxes.length();
        int cp = 0;
        int cs = 0;
        if(boxes.charAt(0) == '1') cp++;
        if(boxes.charAt(n-1) == '1') cs++;
        for(int i = 1;i<n;i++){
            p[i] = p[i-1]+cp;
            if(boxes.charAt(i) == '1') cp++;
            s[n-i-1] = s[n-i]+cs;
            if(boxes.charAt(n-i-1) == '1') cs++; 
        }
        for(int i = 0;i<n;i++){
            arr[i] = p[i]+s[i];
        }
        return arr;

        // int [] arr = new int[boxes.length()];
        // for(int i = 0;i<boxes.length();i++){
        //     int sum = 0;
        //     for(int j = 0;j<boxes.length();j++){
        //         if(boxes.charAt(j)-'0' == 1){
        //             sum+=Math.abs(j-i);
        //         }
        //     }
        //     arr[i] = sum;
        // }
        // return arr;
    }
}