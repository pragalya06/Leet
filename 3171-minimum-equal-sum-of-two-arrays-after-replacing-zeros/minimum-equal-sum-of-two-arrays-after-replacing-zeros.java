class Solution {
    public long minSum(int[] nums1, int[] nums2) {
        long sum1 = 0,sum2 = 0;
        long z1 = 0,z2 = 0;
        for(int i = 0;i<nums1.length;i++){
            if(nums1[i] == 0) z1++;
            sum1+=nums1[i];
        }
        for(int i = 0;i<nums2.length;i++){
            if(nums2[i] == 0) z2++;
            sum2+=nums2[i];
        }
        long min1 = sum1+z1;
        long min2 = sum2+z2;

        if(min1 == min2) return min1;
        if(min1 < min2 && z1 > 0) return min2;
        if(min2 < min1 && z2 > 0) return min1;
        return -1;
    }
}