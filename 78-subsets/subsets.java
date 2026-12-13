// class Solution {
//     void f(int i,int n,int[] nums , List<Integer> set,List<List<Integer>> ans){
//         if(i == n){
//             ans.add(new ArrayList<>(set));
//             return ;
//         }
//         set.add(nums[i]);
//         f(i+1,n,nums,set,ans);
//         set.remove(set.size()-1);
//         f(i+1,n,nums,set,ans);
//     }
//     public List<List<Integer>> subsets(int[] nums) {
//         List<List<Integer>> ans = new ArrayList<>();
//         List<Integer> set = new ArrayList<>();
//         f(0,nums.length,nums,set,ans);
//         return ans;
//     }
// }












class Solution {
    void f(int i,int [] nums,int sum,List<Integer>ds,List<List<Integer>> ans){
        if(i == nums.length){
            ans.add(new ArrayList(ds));
            return;
        }
        ds.add(nums[i]);
        f(i+1,nums,sum+nums[i],ds,ans);
        ds.remove(ds.size()-1);
        f(i+1,nums,sum,ds,ans);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> ds = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        f(0,nums,0,ds,ans);
        return ans;




        // Brute force - powerset

        // int subsets = 1<<nums.length;
        // List<List<Integer>> ans = new ArrayList<>();
        // for(int i = 0;i< subsets;i++){
        //     List<Integer> ds = new ArrayList<>();
        //     for(int j = 0;j<nums.length;j++){
        //         if((i & (1 << j)) != 0){
        //             ds.add(nums[j]);
        //         }
        //     }
        //     ans.add(new ArrayList(ds));
        // }
        // return ans;

    }
}

