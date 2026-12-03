// Shortest Path in Binary Matrix [Medium]
// https://leetcode.com/problems/shortest-path-in-binary-matrix/

class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        if(grid[0][0] == 1 || grid[m-1][n-1]==1){
            return -1;
        }

        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{0,0});

        boolean[][] vis = new boolean[m][n];
        vis[0][0] = true;

        int dis = 1;
        int[] dr = {0,0,-1,1,-1,-1,1,1};
        int[] cr = {1,-1,0,0,-1,1,-1,1};

        while(!q.isEmpty()){
            int size = q.size();
            for(int i = 0;i<size;i++){
                int[] arr = q.poll();
                int row = arr[0];
                int col = arr[1];

                if(col ==n-1 && row == m-1){
                        return dis;
                }

                for(int j = 0;j<8;j++){
                    int r = row + dr[j];
                    int c = col + cr[j];

                    if(r>=0 && r<n && c>=0 && c<m && !vis[r][c] && grid[r][c]==0){
                        q.offer(new int[]{r,c});
                        vis[r][c] = true;
                    }
                }
            }    
            dis++;        
        }

        return -1;
    }
}