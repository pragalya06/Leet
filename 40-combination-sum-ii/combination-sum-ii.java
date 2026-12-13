class Solution {
    void f(int ind,int t,int[] c,List<List<Integer>> ans,List<Integer>ds){
        if(t == 0){
            ans.add(new ArrayList(ds));
            return;
        }
        for(int i = ind;i < c.length;i++){
            if(i>ind && c[i] == c[i-1]) continue;
            if(c[i] > t) break;
            ds.add(c[i]);
            f(i+1,t-c[i],c,ans,ds);
            ds.remove(ds.size()-1);
        }
    }
    public List<List<Integer>> combinationSum2(int[] c, int t) {
       List<List<Integer>> ans = new ArrayList<>();
       List<Integer> ds = new ArrayList<>();
       Arrays.sort(c);
       f(0,t,c,ans,ds);
       return ans;
    }
}