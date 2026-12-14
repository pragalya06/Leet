class Solution {
    void f(int ind,int [] nums,int t,List<List<Integer>> ans,List<Integer> ds){
        if(ind == nums.length || t == 0){
            if(t == 0){
                ans.add(new ArrayList(ds));
                return;
            }
            return;
        }
        for(int i = ind;i<nums.length;i++){
            if(i > ind && nums[i]==nums[i-1]) continue;
            if(t<nums[i]) break;
            ds.add(nums[i]);
            f(i+1,nums,t-nums[i],ans,ds);
            ds.remove(ds.size()-1);
        }
    }
    public List<List<Integer>> combinationSum2(int[] c, int t) {
       List<List<Integer>> ans = new ArrayList<>();
       List<Integer> ds = new ArrayList<>();
       Arrays.sort(c);
       f(0,c,t,ans,ds);
       return ans;
    }
}