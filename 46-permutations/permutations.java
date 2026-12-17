class Solution {
    // void f(int ind,int [] nums,List<Integer> ds,List<List<Integer>> ans,boolean [] map){
    //     if(ds.size() == nums.length){
    //         ans.add(new ArrayList(ds));
    //         return;
    //     }
    //     for(int i = 0;i < nums.length;i++){
    //         if(map[i] == false){
    //             ds.add(nums[i]);
    //             map[i] = true;
    //             f(i+1,nums,ds,ans,map);
    //             ds.remove(ds.size()-1);
    //             map[i] = false;
    //         }
    //     }
    // }
    // public List<List<Integer>> permute(int[] nums) {
    //     List<List<Integer>> ans = new ArrayList<>();
    //     List<Integer> ds = new ArrayList<>();
    //     boolean [] map = new boolean[nums.length];
    //     f(0,nums,ds,ans,map);
    //     return ans;
    //void f(int ind,int [] nums,List<List<Integer>> ans){
    //     if(ind == nums.length){
    //         List<Integer> ds = new ArrayList<>();
    //         for(int i = 0;i<nums.length;i++){
    //             ds.add(nums[i]);
    //         }
    //         ans.add(new ArrayList(ds));
    //         return;
    //     }
    //     for(int i = ind;i<nums.length;i++){
    //         swap(ind,i,nums);
    //         f(ind+1,nums,ans);
    //         swap(ind,i,nums);
    //     }
    // }
    // void swap(int i,int j,int []nums){
    //     int t = nums[i];
    //     nums[i] = nums[j];
    //     nums[j] = t;
    // }
    void f(int ind ,List<Integer> ds,int [] vis,int[] nums,List<List<Integer>> ans){
        if(ind == nums.length){
            ans.add(new ArrayList<>(ds));
            return;
        }
        for(int i = 0;i<nums.length;i++){
            if(vis[i]==1){
                continue;
            }
            vis[i]=1;
            ds.add(nums[i]);
            f(ind+1,ds,vis,nums,ans);
            ds.remove(ds.size()-1);
            vis[i] = 0;
        }
    }
     public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ds = new ArrayList<>();
        int [] vis = new int[nums.length];
        f(0,ds,vis,nums,ans);
        return ans;
     
    }
}