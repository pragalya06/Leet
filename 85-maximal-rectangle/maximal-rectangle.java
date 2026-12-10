class Solution {
    int largehist(int [][] heights , int i){
        Stack<Integer> st = new Stack<>();
        int max = 0;
        int n = heights[i].length;
        for(int a = 0;a<n;a++){
            while(!st.isEmpty() && heights[i][a] <= heights[i][st.peek()]){
                int element = heights[i][st.pop()];
                int nse = a;
                int pse = st.isEmpty() ? -1:st.peek();
                max = Math.max(max,element*(nse-pse-1));
            }
            st.push(a);
        }
        while(!st.isEmpty()){
            int element = heights[i][st.pop()];
            int nse = n;
            int pse =  st.isEmpty() ? -1:st.peek();
            max = Math.max(max,element*(nse-pse-1));
        }
        return max;
    }
    public int maximalRectangle(char[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int [][] prefixsum = new int[n][m];
        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(matrix[i][j] == '1'){
                prefixsum[i][j] = 1;
                    if(i > 0){
                        prefixsum[i][j] += prefixsum[i-1][j];
                    }
            }
        else{
            prefixsum[i][j] = 0;
        }
    }
        }
        int max = 0;
        for(int i = 0;i<n;i++){
            max = Math.max(largehist(prefixsum,i),max);
        }
        return max;
    }
}