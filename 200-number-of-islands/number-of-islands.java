class Solution {
    void island(char [][] grid,int i,int j){
        int r = grid.length;
        int c = grid[0].length;
        if( i >=r || j >= c || i <0 || j <0 || grid[i][j]!='1'){
            return; 
        }
        grid[i][j] = 0;
        island(grid,i+1,j);
        island(grid,i,j+1);
        island(grid,i-1,j);
        island(grid,i,j-1);
    }
    public int numIslands(char[][] grid) {
        int count = 0;
        for(int i = 0;i<grid.length;i++){
            for(int j = 0;j<grid[0].length;j++){
                if(grid[i][j] == '1'){
                    count++;
                    island(grid,i,j);
                }
            }
        }
        return count;
    }
}