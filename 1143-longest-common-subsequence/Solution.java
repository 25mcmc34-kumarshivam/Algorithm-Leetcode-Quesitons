import java.util.*;

class Solution {
    public int longestCommonSubsequence(String text1,String text2) {
        int[] dp=new int[text2.length()+1];
        for(int i=0;i<text1.length();i++) {
            int diagonal=0;
            for(int j=1;j<dp.length;j++) {
                int above=dp[j];
                dp[j]=text1.charAt(i)==text2.charAt(j-1) ? diagonal+1 : Math.max(above,dp[j-1]);
                diagonal=above;
            }
        }
        return dp[text2.length()];
    }
}
