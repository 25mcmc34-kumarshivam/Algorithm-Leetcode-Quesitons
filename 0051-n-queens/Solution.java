import java.util.*;

class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result=new ArrayList<>();
        char[][] board=new char[n][n];
        for(char[] row:board) Arrays.fill(row,'.');
        place(board,0,new boolean[n],new boolean[2*n-1],new boolean[2*n-1],result);
        return result;
    }
    private void place(char[][] board,int row,boolean[] cols,boolean[] down,boolean[] up,List<List<String>> result) {
        int n=board.length;
        if(row==n) {
            List<String> solution=new ArrayList<>();
            for(char[] line:board) solution.add(new String(line));
            result.add(solution);
            return;
        }
        for(int col=0;col<n;col++) {
            int a=row-col+n-1, b=row+col;
            if(cols[col] || down[a] || up[b]) continue;
            cols[col]=down[a]=up[b]=true;
            board[row][col]='Q';
            place(board,row+1,cols,down,up,result);
            board[row][col]='.';
            cols[col]=down[a]=up[b]=false;
        }
    }
}
