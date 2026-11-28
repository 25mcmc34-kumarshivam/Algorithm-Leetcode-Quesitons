import java.util.*;

class Solution {
    public int majorityElement(int[] nums) {
        int candidate=0, votes=0;
        for(int n:nums) {
            if(votes==0) candidate=n;
            votes+=n==candidate ? 1 : -1;
        }
        return candidate;
    }
}
