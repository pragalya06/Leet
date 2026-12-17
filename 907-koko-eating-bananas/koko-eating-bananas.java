class Solution {
    boolean check(int mid,int[] nums,int h){
        long sum = 0;
        for(int i = 0;i< nums.length;i++){
            sum += (nums[i] + (long)mid - 1) / mid;
            if(sum > h) return false;
        }
        return true;
    }
    public int minEatingSpeed(int[] nums, int h) {
        int lo = 1;
        int hi = 0 ;
        for(int i = 0;i<nums.length;i++){
            hi = Math.max(hi,nums[i]);
        }
        while(lo <=hi){
            int mid = lo+(hi-lo)/2;
            if(check(mid,nums,h)) hi = mid - 1;
            else lo = mid+1;
        }
        return lo;
    }
}