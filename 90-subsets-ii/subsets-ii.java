class Solution {
    void f(int ind,int [] nums,List<List<Integer>> ans,List<Integer> ds){
        ans.add(new ArrayList(ds));
        for(int i = ind;i<nums.length;i++){
            if(i > ind && nums[i]==nums[i-1]) continue;
            if(i<nums.length) {
                ds.add(nums[i]);
                f(i+1,nums,ans,ds);
                ds.remove(ds.size()-1);
            }
            continue;
        }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ds = new ArrayList<>();
        Arrays.sort(nums);
        f(0,nums,ans,ds);
        return ans;
    } 
}