class Solution {
    void f(int i,int[]c,int t,List<Integer> ds,List<List<Integer>> ans){
        if(i == c.length || t == 0){
            if(t == 0){
                ans.add(new ArrayList(ds));
                return;
            }
            return;
        }
        if(t >= c[i]){
            ds.add(c[i]);
            f(i,c,t-c[i],ds,ans);
            ds.remove(ds.size()-1);
        }
        f(i+1,c,t,ds,ans);
    }
    public List<List<Integer>> combinationSum(int[] c, int t) {
        List <List<Integer>> ans = new ArrayList<>();
        List <Integer> ds = new ArrayList<>();
        f(0,c,t,ds,ans);
        return ans;
    }
}