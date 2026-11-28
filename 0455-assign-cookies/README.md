# 455. Assign Cookies

[LeetCode problem](https://leetcode.com/problems/assign-cookies/description/) · [Java solution](Solution.java)

## English

### What the problem asks

Each child needs a cookie at least as large as their greed value. Give at most one to each child and maximize the number satisfied.

### Why this approach works

Try the smallest unsatisfied demand first. A cookie too small for it cannot fit any later demand. If it fits, using it now saves larger cookies for larger demands.

### Worked example

With g=[1,2,3] and s=[1,1,3], the first 1 satisfies demand 1, the second 1 is skipped, and 3 satisfies demand 2. Answer is 2.

### Time and space

O(g log g + s log s + g + s) time for g children and s cookies. Matching itself uses O(1) auxiliary space; sorting uses the Java implementation's workspace.

### Line-by-line walkthrough

| Line | Java code | What it does |
| --- | --- | --- |
| [1](Solution.java#L1) | `import java.util.*;` | Make Java utility classes available. This import is optional when no utilities are used. |
| [3](Solution.java#L3) | `class Solution {` | Define the Solution class LeetCode calls. |
| [4](Solution.java#L4) | `public int findContentChildren(int[] g,int[] s) {` | Receive greed values and available cookie sizes. |
| [5](Solution.java#L5) | `Arrays.sort(g);` | Sort the requirements smallest first. |
| [6](Solution.java#L6) | `Arrays.sort(s);` | Sort available cookie sizes smallest first. |
| [7](Solution.java#L7) | `int child=0;` | The child pointer is both the next demand index and the number satisfied. |
| [8](Solution.java#L8) | `for(int cookie:s) if(child<g.length && cookie>=g[child]) child++;` | For each cookie, check the pointer bounds first, then test size and advance on success. |
| [9](Solution.java#L9) | `return child;` | Return the number of successful assignments. |

Blank lines improve readability. A standalone closing brace ends the current block.

## Hinglish

### Question kya pooch raha hai?

Har child ko apni greed value jitni ya usse badi cookie chahiye. Har child ko zyada se zyada ek cookie do aur maximum children satisfy karo.

### Ye approach kyun?

Sabse chhoti unsatisfied demand pehle try karo. Uske liye cookie chhoti hai toh baaki demands ke liye bhi chhoti hai. Fit ho toh abhi use karo aur badi cookies aage ke liye bachao.

### Example step by step

g=[1,2,3] aur s=[1,1,3] mein pehli 1 demand 1 ko satisfy karti hai. Doosri 1 skip hoti hai aur 3 demand 2 ko satisfy karti hai. Answer 2.

### Time aur space

g children aur s cookies ke liye time O(g log g + s log s + g + s). Matching ki extra space O(1) hai. Sorting ki space Java implementation par depend karti hai.

### Code line by line

| Line | Java code | Is line ka kaam |
| --- | --- | --- |
| [1](Solution.java#L1) | `import java.util.*;` | Java utility classes available karo. Jahan utilities use nahi hoti, wahaan ye import optional hai. |
| [3](Solution.java#L3) | `class Solution {` | Solution class define karo jise LeetCode call karta hai. |
| [4](Solution.java#L4) | `public int findContentChildren(int[] g,int[] s) {` | Greed values aur cookie sizes lo. |
| [5](Solution.java#L5) | `Arrays.sort(g);` | Requirements ko chhote se bade order mein sort karo. |
| [6](Solution.java#L6) | `Arrays.sort(s);` | Cookie sizes ko chhote se bade order mein sort karo. |
| [7](Solution.java#L7) | `int child=0;` | Child pointer agli demand ka index bhi hai aur satisfied children ka count bhi. |
| [8](Solution.java#L8) | `for(int cookie:s) if(child<g.length && cookie>=g[child]) child++;` | Har cookie par pehle pointer bounds check karo. Phir size check karo aur fit ho toh pointer aage badhao. |
| [9](Solution.java#L9) | `return child;` | Successful assignments ka count return karo. |

Blank lines readability ke liye hain. Akeli closing brace current block band karti hai.

## Complete Java solution

```java
import java.util.*;

class Solution {
    public int findContentChildren(int[] g,int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int child=0;
        for(int cookie:s) if(child<g.length && cookie>=g[child]) child++;
        return child;
    }
}
```
