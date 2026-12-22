class Pair{
    int row;
    int col;
    Pair(int row,int col){
        this.row = row;
        this.col = col;
    }
}
class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<Pair> q = new LinkedList<>();
        int[][] vis = new int[m][n];
        int cnt_fresh = 0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2){
                    q.offer(new Pair(i,j));
                    vis[i][j] = 1;
                }
                if(grid[i][j]==1) cnt_fresh++;
            }
        }
        if(cnt_fresh == 0) return 0;
        int[] drow = {-1,0,1,0};
        int[] dcol = {0,1,0,-1};
        int l = 0;
        while(!q.isEmpty()){
            int s = q.size();
            for(int i=0;i<s;i++){
                int r = q.peek().row;
                int c = q.peek().col;
                q.poll();
                for(int d=0;d<4;d++){
                    int nrow = r + drow[d];
                    int ncol = c + dcol[d];
                    if(nrow>=0 && nrow<m && ncol>=0 && ncol<n &&grid[nrow][ncol]==1 && vis[nrow][ncol]==0){
                        q.offer(new Pair(nrow,ncol));
                        vis[nrow][ncol] = 1;
                        cnt_fresh--;
                    }
                }
            }
            l++;
        }
        return cnt_fresh==0 ? l-1 : -1;
    }
}