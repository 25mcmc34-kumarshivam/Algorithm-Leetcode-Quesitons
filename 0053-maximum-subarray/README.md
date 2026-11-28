# 53. Maximum Subarray

[LeetCode problem](https://leetcode.com/problems/maximum-subarray/description/) · [Java solution](Solution.java)

## English

### What the problem asks

Find the largest sum of a nonempty contiguous part of the array.

### Why this approach works

A subarray ending at the current index either starts there or extends the best one ending at the previous index. Track the best ending sum and best overall sum separately.

### Worked example

For [-2,3,-1,4], the ending sums are -2,3,2,6. The answer is 6 from [3,-1,4].

### Time and space

O(n) time and O(1) extra space.

### Line-by-line walkthrough

| Java line | What it does |
| --- | --- |
| [1](Solution.java#L1) | Make Java utility classes available. This import is optional when no utilities are used. |
| [3](Solution.java#L3) | Define the Solution class LeetCode calls. |
| [4](Solution.java#L4) | Accept the nonempty input array. |
| [5](Solution.java#L5) | Start both sums from the first value so an all-negative input works. |
| [6](Solution.java#L6) | Start the loop at index 1 because index 0 is handled. |
| [7](Solution.java#L7) | Choose the larger sum between starting here and extending the last subarray. |
| [8](Solution.java#L8) | Update the best sum found anywhere so far. |
| [10](Solution.java#L10) | Return the best sum. |

Blank lines improve readability. A standalone closing brace ends the current block.

## Hinglish

### Question kya pooch raha hai?

Array ke lagataar elements ka nonempty part chuno jiska sum maximum ho.

### Ye approach kyun?

Current index par khatam hone wala subarray ya yahin start hoga ya pichhle index par khatam hone wale best subarray ko extend karega. Ending sum aur overall best alag rakho.

### Example step by step

[-2,3,-1,4] mein ending sums -2,3,2,6 hain. [3,-1,4] se answer 6 aata hai.

### Time aur space

Time O(n) aur extra space O(1).

### Code line by line

| Java line | Is line ka kaam |
| --- | --- |
| [1](Solution.java#L1) | Java utility classes available karo. Jahan utilities use nahi hoti, wahaan ye import optional hai. |
| [3](Solution.java#L3) | Solution class define karo jise LeetCode call karta hai. |
| [4](Solution.java#L4) | Nonempty input array lo. |
| [5](Solution.java#L5) | Dono sums first value se start karo taaki all-negative input bhi sahi chale. |
| [6](Solution.java#L6) | Index 0 handle ho gaya hai, isliye loop index 1 se start karo. |
| [7](Solution.java#L7) | Yahin se start karne aur last subarray extend karne mein se bada sum lo. |
| [8](Solution.java#L8) | Ab tak ka overall best sum update karo. |
| [10](Solution.java#L10) | Best sum return karo. |

Blank lines readability ke liye hain. Akeli closing brace current block band karti hai.
