class Solution {
    void f(int ind,int n,int k,List<List<Integer>> ans,List<Integer> ds){
        if(n == 0 || ds.size() == k){
            if(n==0 && ds.size() == k){
                ans.add(new ArrayList<>(ds));
                return;   
            }
            return;           
        }
        for(int i = ind;i<=9;i++){
            if(n < i) break;
            ds.add(i);
            f(i+1,n-i,k,ans,ds);
            ds.remove(ds.size()-1);
        }
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ds = new ArrayList<>();
        f(1,n,k,ans,ds);
        return ans;
    }
}