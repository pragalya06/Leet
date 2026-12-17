class Solution {
    void f(int ind,int n,int k, List<List<Integer>> ans,List<Integer> ds){
        if(ds.size() == k){
            ans.add(new ArrayList<>(ds));
            return;
        }
        for(int i = ind;i<=n;i++){
            ds.add(i);
            f(i+1,n,k,ans,ds);
            ds.remove(ds.size()-1);
        }
    }
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ds =new ArrayList<>();
        f(1,n,k,ans,ds);
        return ans;
    }
}