class Solution {
    void bsearch(int [] nums , int target , boolean isstart , int [] ans){
        int start = 0;
        int end = nums.length-1;
        int index = -1;
        while(start <= end){
            int mid = start + (end - start)/2;
            if(target < nums[mid]) end = mid-1;
            else if(target > nums[mid]) start = mid+1;
            else{
                index = mid;
                if(isstart){
                    end = mid-1;
                    ans[0] = index;
                }
                else{
                    start = mid+1;
                    ans[1] = index;
                }
            }
        }
    }
    public int[] searchRange(int[] nums, int target) {


        // Byts Class:


    //     int n=nums.length;
    //     int l=0,r=n-1,first=-1;
    //     while(l<=r)
    //     {
    //         int mid=(l+r)/2;
    //         if(nums[mid] == target)
    //         {
    //             first = mid;
    //             r=mid-1;
    //         }
    //         else if(nums[mid]< target) l=mid+1;
    //         else r=mid-1;
    //     }
    //     l=0;
    //     r=n-1;
    //     int last=-1;
    //     while(l<=r)
    //     {
    //         int mid=(l+r)/2;
    //         if(nums[mid] == target)
    //         {
    //             last = mid;
    //             l=mid+1;
    //         }
    //         else if(nums[mid]< target) l=mid+1;
    //         else r=mid-1;
    //     }
    //     int [] a={first,last};
    //     return a;
    // }
   
    int [] ans = {-1,-1};
    bsearch(nums,target,true,ans);
    bsearch(nums,target,false,ans);
    return ans;


    // Brute Force Method:


    // int [] ans = {-1,-1};
    // for(int i = 0;i<nums.length;i++){
    //     if(nums[i] == target){
    //         ans[0] = i;
    //         break;
    //     }
    // }
    // for(int i = nums.length-1;i>=0;i--){
    //     if(nums[i] == target){
    //         ans[1] = i;
    //         break;
    //     }
    // }
    // return ans;
    }


}

