class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque <Integer> dq = new ArrayDeque<>();
        int n = nums.length;
        int [] ans = new int[n-k+1];
        for(int i = 0;i<n;i++){
            if(!dq.isEmpty() && i-(k-1) > dq.peekFirst()){
                dq.removeFirst();
            }
            while(!dq.isEmpty() && nums[i] >= nums[dq.peekLast()])
            {
                dq.removeLast();
            }
            dq.addLast(i);
            if(i >= k-1) ans[i - (k -1) ] = nums[dq.peekFirst()];
        }
        return ans;

        //Brute force solution

        // int n = nums.length;
        // int [] ans = new int[n-k+1];
        // for(int i = 0;i<=n-k;i++){
        //     int max = nums[i];
        //     for(int j = i;j<i+k;j++){
        //         max = Math.max(max,nums[j]);
        //     }
        //     ans[i] = max;
        // }
        // return ans;
    }
}