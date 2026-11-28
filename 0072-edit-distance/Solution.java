import java.util.*;

class Solution {
    public int minDistance(String word1,String word2) {
        int[] dp=new int[word2.length()+1];
        for(int j=0;j<dp.length;j++) dp[j]=j;
        for(int i=1;i<=word1.length();i++) {
            int diagonal=dp[0];
            dp[0]=i;
            for(int j=1;j<dp.length;j++) {
                int above=dp[j];
                dp[j]=word1.charAt(i-1)==word2.charAt(j-1) ? diagonal
                    : 1+Math.min(diagonal,Math.min(above,dp[j-1]));
                diagonal=above;
            }
        }
        return dp[word2.length()];
    }
}
