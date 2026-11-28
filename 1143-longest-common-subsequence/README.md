# 1143. Longest Common Subsequence

[LeetCode problem](https://leetcode.com/problems/longest-common-subsequence/description/) · [Java solution](Solution.java)

## English

### What the problem asks

Return the longest length obtainable by deleting characters from both strings while preserving the remaining order. Characters may be skipped between matches.

### Why this approach works

Each pair of prefixes has its own best length. Matching last characters extend the smaller pair's best by one. On a mismatch, skip either last character and keep the larger result.

### Worked example

For abcde and ace, match a, c, e in order. The final array for prefixes of ace is [0,1,2,3], giving 3.

### Time and space

O(mn) time and O(n) space for positive string lengths m and n.

### Line-by-line walkthrough

| Java line | What it does |
| --- | --- |
| [1](Solution.java#L1) | Make Java utility classes available. This import is optional when no utilities are used. |
| [3](Solution.java#L3) | Define the Solution class LeetCode calls. |
| [4](Solution.java#L4) | Receive both strings. |
| [5](Solution.java#L5) | Allocate one cell per second-string prefix. All start at zero for an empty first prefix. |
| [6](Solution.java#L6) | Add the next first-string character per row. |
| [7](Solution.java#L7) | Start with a zero diagonal because the second prefix can be empty. |
| [8](Solution.java#L8) | Visit nonempty second-string prefixes left to right. |
| [9](Solution.java#L9) | Save the previous row's value above before overwriting it. |
| [10](Solution.java#L10) | Compare the two last characters. Extend the old diagonal on a match or take the larger of above and left. |
| [11](Solution.java#L11) | Move the saved above value into diagonal for the next column. |
| [14](Solution.java#L14) | Return the best length for both complete strings. |

Blank lines improve readability. A standalone closing brace ends the current block.

## Hinglish

### Question kya pooch raha hai?

Dono strings se characters delete karke milne wali longest common sequence ki length do. Bache characters ka order same hona chahiye aur beech ke characters skip kar sakte ho.

### Ye approach kyun?

Har prefix pair ka apna best length hai. Last characters match hon toh chhote pair ke best mein one jodo. Mismatch par dono taraf se ek-ek last character skip karne ke options mein se bada result lo.

### Example step by step

abcde aur ace mein a, c, e order mein match hote hain. ace ke prefixes ki final array [0,1,2,3] hai. Answer 3.

### Time aur space

Positive string lengths m aur n ke liye time O(mn) aur space O(n).

### Code line by line

| Java line | Is line ka kaam |
| --- | --- |
| [1](Solution.java#L1) | Java utility classes available karo. Jahan utilities use nahi hoti, wahaan ye import optional hai. |
| [3](Solution.java#L3) | Solution class define karo jise LeetCode call karta hai. |
| [4](Solution.java#L4) | Dono strings lo. |
| [5](Solution.java#L5) | Second string ki har prefix ka cell banao. Empty first prefix ke liye sab zero se start hain. |
| [6](Solution.java#L6) | Har row mein first string ka agla character add karo. |
| [7](Solution.java#L7) | Diagonal zero se start karo kyunki second prefix empty ho sakta hai. |
| [8](Solution.java#L8) | Nonempty second prefixes left se right visit karo. |
| [9](Solution.java#L9) | Overwrite se pehle previous row ka upar wala value save karo. |
| [10](Solution.java#L10) | Dono last characters compare karo. Match par purane diagonal mein one jodo, warna upar aur left mein se bada lo. |
| [11](Solution.java#L11) | Saved upar wala value next column ka diagonal bana do. |
| [14](Solution.java#L14) | Dono complete strings ke liye best length return karo. |

Blank lines readability ke liye hain. Akeli closing brace current block band karti hai.
