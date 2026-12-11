class Solution {
    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
        int len = fruits.length;
        for(int i = 0;i<fruits.length;i++){
            for(int j = 0;j<baskets.length;j++){
                if(baskets[j] >= fruits[i]){
                    len--;
                    baskets[j] = 0;
                    break;
                }
            }
        }
        return len;
    }
}