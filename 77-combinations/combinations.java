class Solution {
    void f(int i,int n,List<Integer> ds,int k,List<List<Integer>> ans){
        if(ds.size() == k || i == n){
            if(ds.size() == k){
                ans.add(new ArrayList<>(ds));
                return;
            }
            return;
        }
        ds.add(i+1);
        f(i+1,n,ds,k,ans);
        ds.remove(ds.size()-1);
        f(i+1,n,ds,k,ans);
    }
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ds = new ArrayList<>();
        f(0,n,ds,k,ans);
        return ans;
    }
}