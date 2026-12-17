class Solution {
    void f(int i,int [] nums,int t,List<Integer> ds,List<List<Integer>> ans){
        if(t == 0 || i == nums.length){
            if(t == 0){
                ans.add(new ArrayList(ds));
                return;
            }
            return;
        }
        if(t >= nums[i]){
            ds.add(nums[i]);
            f(i,nums,t-nums[i],ds,ans);
            ds.remove(ds.size()-1);
        }
        f(i+1,nums,t,ds,ans);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ds = new ArrayList<>();
        f(0,candidates, target,ds,ans);
        return ans;
    }
}