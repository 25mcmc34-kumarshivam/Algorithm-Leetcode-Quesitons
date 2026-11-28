import java.util.*;

class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,Comparator.comparingInt(interval -> interval[1]));
        int end=Integer.MIN_VALUE, removed=0;
        for(int[] interval:intervals) {
            if(interval[0]<end) removed++;
            else end=interval[1];
        }
        return removed;
    }
}
