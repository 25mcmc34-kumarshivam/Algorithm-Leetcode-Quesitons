import java.util.*;

class Solution {
    public int slidingPuzzle(int[][] board) {
        int[][] neighbors={{1,3},{0,2,4},{1,5},{0,4},{1,3,5},{2,4}};
        StringBuilder start=new StringBuilder();
        for(int[] row:board) for(int n:row) start.append(n);
        Queue<String> queue=new ArrayDeque<>();
        Set<String> seen=new HashSet<>();
        queue.add(start.toString());
        seen.add(start.toString());
        for(int moves=0;!queue.isEmpty();moves++) {
            for(int remaining=queue.size();remaining>0;remaining--) {
                String state=queue.remove();
                if(state.equals("123450")) return moves;
                int zero=state.indexOf('0');
                for(int swap:neighbors[zero]) {
                    char[] next=state.toCharArray();
                    next[zero]=next[swap];
                    next[swap]='0';
                    String key=new String(next);
                    if(seen.add(key)) queue.add(key);
                }
            }
        }
        return -1;
    }
}
