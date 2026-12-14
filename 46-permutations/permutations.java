class Solution {
    void f(int ind,int [] nums,List<Integer> ds,List<List<Integer>> ans,boolean [] map){
        if(ds.size() == nums.length){
            ans.add(new ArrayList(ds));
            return;
        }
        for(int i = 0;i < nums.length;i++){
            if(map[i] == false){
                ds.add(nums[i]);
                map[i] = true;
                f(i+1,nums,ds,ans,map);
                ds.remove(ds.size()-1);
                map[i] = false;
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ds = new ArrayList<>();
        boolean [] map = new boolean[nums.length];
        f(0,nums,ds,ans,map);
        return ans;
    }
}