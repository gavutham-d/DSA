class Solution {
    public char[][] rotateTheBox(char[][] b) {
        int m = b.length,n = b[0].length;
        char[][] res = new char[n][m];
        for(char[] ch:res) Arrays.fill(ch,'.');
        int r2 = res.length-1;
        int c2 = 0;
        for(int r1=m-1;r1>=0;r1--){
            for(int c1=n-1;c1>=0;c1--){
                if(b[r1][c1]=='#'){
                    res[r2][c2]='#';
                    r2--;
                }
                else if(b[r1][c1]=='*'){
                    res[c1][c2]='*';
                    r2=c1-1;
                }
            }
            r2 = n-1;
            c2++;
        }
        return res;
    }
}