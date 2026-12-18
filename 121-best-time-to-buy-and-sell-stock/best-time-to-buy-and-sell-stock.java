class Solution {
    public int maxProfit(int[] p) {
    //    int l = 0;
    //    int r = 0;
    //    int max = 0;
    //    while(r < p.length){
    //     if (p[l]>p[r]) {
    //         l = r;
    //     }
    //     max = Math.max(max,p[r]-p[l]);
    //     r++;
    //    }
    //    return max;
    int min =Integer.MAX_VALUE;
    int max = Integer.MIN_VALUE;
    for(int i = 0;i<p.length;i++){
        min = Math.min(min,p[i]);
        int profit = p[i] - min;
        max = Math.max(max,profit);
    }
    return max;
    }
}