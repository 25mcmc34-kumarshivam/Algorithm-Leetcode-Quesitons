import java.util.*;

class Solution {
    public int findCircleNum(int[][] isConnected) {
        boolean[] seen=new boolean[isConnected.length];
        int count=0;
        for(int i=0;i<seen.length;i++) {
            if(seen[i]) continue;
            count++;
            visit(i,isConnected,seen);
        }
        return count;
    }
    private void visit(int city,int[][] graph,boolean[] seen) {
        seen[city]=true;
        for(int next=0;next<seen.length;next++)
            if(graph[city][next]==1 && !seen[next]) visit(next,graph,seen);
    }
}
