class Solution {
    void f(int i,int [] nums,List<Integer> ds,int k,List<List<Integer>> ans){
        if(ds.size() == k || i == nums.length){
            if(ds.size() == k){
                ans.add(new ArrayList<>(ds));
                return;
            }
            return;
        }
        ds.add(nums[i]);
        f(i+1,nums,ds,k,ans);
        ds.remove(ds.size()-1);
        f(i+1,nums,ds,k,ans);
    }
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ds = new ArrayList<>();
        int [] nums = new int[n];
        for(int i = 0;i<n;i++){
            nums[i] = i+1;
        }
        f(0,nums,ds,k,ans);
        return ans;
    }
}