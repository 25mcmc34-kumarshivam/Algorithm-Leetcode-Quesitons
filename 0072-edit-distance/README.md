# 72. Edit Distance

[LeetCode problem](https://leetcode.com/problems/edit-distance/description/) · [Java solution](Solution.java)

## English

### What the problem asks

Find the fewest character insertions, deletions, or replacements needed to turn word1 into word2.

### Why this approach works

Solve for progressively longer prefixes. Every cell needs three neighbors, so one array and a saved diagonal value suffice.

### Worked example

With cat and cut, replace a with u for one edit. Costs against prefixes of cut start at [0,1,2,3] and end at [3,2,2,1].

### Time and space

O(mn + m + n) time and O(n) space for word lengths m and n.

### Line-by-line walkthrough

| Line | Java code | What it does |
| --- | --- | --- |
| [1](Solution.java#L1) | `import java.util.*;` | Make Java utility classes available. This import is optional when no utilities are used. |
| [3](Solution.java#L3) | `class Solution {` | Define the Solution class LeetCode calls. |
| [4](Solution.java#L4) | `public int minDistance(String word1,String word2) {` | Take the source word and the target word. |
| [5](Solution.java#L5) | `int[] dp=new int[word2.length()+1];` | Allocate a cell for every target prefix length including zero. |
| [6](Solution.java#L6) | `for(int j=0;j<dp.length;j++) dp[j]=j;` | An empty source takes j insertions to form j characters. |
| [7](Solution.java#L7) | `for(int i=1;i<=word1.length();i++) {` | Extend the source prefix by one character each round. |
| [8](Solution.java#L8) | `int diagonal=dp[0];` | Save the old column-zero value for the first diagonal. |
| [9](Solution.java#L9) | `dp[0]=i;` | A source of length i takes i deletions to become empty. |
| [10](Solution.java#L10) | `for(int j=1;j<dp.length;j++) {` | Process target prefixes from left to right. |
| [11](Solution.java#L11) | `int above=dp[j];` | Save the old value above before this cell changes. |
| [12](Solution.java#L12) | `dp[j]=word1.charAt(i-1)==word2.charAt(j-1) ? diagonal` | If the last characters match, reuse the diagonal cost. |
| [13](Solution.java#L13) | `: 1+Math.min(diagonal,Math.min(above,dp[j-1]));` | Otherwise add one to the cheapest neighbor. Diagonal replaces, above deletes, and left inserts. |
| [14](Solution.java#L14) | `diagonal=above;` | Carry the old above value forward as the next diagonal. |
| [17](Solution.java#L17) | `return dp[word2.length()];` | Return the cost for both full words. |

Blank lines improve readability. A standalone closing brace ends the current block.

## Hinglish

### Question kya pooch raha hai?

word1 ko word2 banane ke liye minimum insertions, deletions ya replacements gino.

### Ye approach kyun?

Chhote prefixes se start karke bade prefixes solve karo. Har cell ko teen neighbors chahiye, isliye ek array aur saved diagonal kaafi hai.

### Example step by step

cat se cut ke liye a ko u se replace karo. cut ke prefixes ki costs pehle [0,1,2,3] aur aakhir mein [3,2,2,1] hain.

### Time aur space

Word lengths m aur n ke liye time O(mn + m + n) aur space O(n).

### Code line by line

| Line | Java code | Is line ka kaam |
| --- | --- | --- |
| [1](Solution.java#L1) | `import java.util.*;` | Java utility classes available karo. Jahan utilities use nahi hoti, wahaan ye import optional hai. |
| [3](Solution.java#L3) | `class Solution {` | Solution class define karo jise LeetCode call karta hai. |
| [4](Solution.java#L4) | `public int minDistance(String word1,String word2) {` | Source aur target word lo. |
| [5](Solution.java#L5) | `int[] dp=new int[word2.length()+1];` | Target ki har prefix length ke liye cell banao, zero ke liye bhi. |
| [6](Solution.java#L6) | `for(int j=0;j<dp.length;j++) dp[j]=j;` | Khaali source se j characters banane ko j insertions chahiye. |
| [7](Solution.java#L7) | `for(int i=1;i<=word1.length();i++) {` | Har round mein source prefix ek character bada karo. |
| [8](Solution.java#L8) | `int diagonal=dp[0];` | Purana column-zero value pehle diagonal ke liye save karo. |
| [9](Solution.java#L9) | `dp[0]=i;` | Length i ke source ko khaali karne mein i deletions chahiye. |
| [10](Solution.java#L10) | `for(int j=1;j<dp.length;j++) {` | Target prefixes left se right process karo. |
| [11](Solution.java#L11) | `int above=dp[j];` | Cell change hone se pehle purana upar wala value save karo. |
| [12](Solution.java#L12) | `dp[j]=word1.charAt(i-1)==word2.charAt(j-1) ? diagonal` | Last characters match hain toh diagonal cost use karo. |
| [13](Solution.java#L13) | `: 1+Math.min(diagonal,Math.min(above,dp[j-1]));` | Warna cheapest neighbor mein ek jodo. Diagonal replace, upar delete aur left insert hai. |
| [14](Solution.java#L14) | `diagonal=above;` | Purane upar wale value ko next diagonal banao. |
| [17](Solution.java#L17) | `return dp[word2.length()];` | Dono full words ki cost return karo. |

Blank lines readability ke liye hain. Akeli closing brace current block band karti hai.

## Complete Java solution

```java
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
```
