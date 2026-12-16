class Solution {
    boolean check (int mid,int [] arr,int k){
        int seg = 1,sum = 0;
        for(int i = 0;i<arr.length;i++){
            sum +=arr[i];
            if(sum > mid){
                seg++;
                sum = arr[i];
            }
        }
        if(seg <= k ) return true;
        return false;
    }
    public int splitArray(int[] nums, int k) {
        int lo =0,hi = 0;
        for(int i = 0;i<nums.length;i++){
            hi+=nums[i];
            lo = Math.max(lo,nums[i]);
        }
        while(lo <=hi){
            int mid = (lo+hi)/2;
            if(check(mid,nums,k)) hi = mid-1;
            else lo = mid+1;
        }
        return lo;
    }
}