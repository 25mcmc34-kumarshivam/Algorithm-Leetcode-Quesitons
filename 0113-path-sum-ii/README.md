# 113. Path Sum II

[LeetCode problem](https://leetcode.com/problems/path-sum-ii/description/) · [Java solution](Solution.java)

## English

### What the problem asks

Return all root-to-leaf paths whose node values add up to targetSum. LeetCode supplies TreeNode.

### Why this approach works

Carry a path and the amount still needed down each branch. Copy a matching leaf path and undo each addition on return so sibling branches see the right prefix.

### Worked example

Root 5 with leaves 4 and 2 and target 9 gives remainders 9→4→0 and 9→4→2. Only [5,4] qualifies.

### Time and space

O(n + P) time, O(h) working space, O(P) output space for n nodes, height h, and P returned values.

### Line-by-line walkthrough

| Java line | What it does |
| --- | --- |
| [1](Solution.java#L1) | Make Java utility classes available. This import is optional when no utilities are used. |
| [3](Solution.java#L3) | Define the Solution class LeetCode calls. |
| [4](Solution.java#L4) | Accept the tree root and desired sum. |
| [5](Solution.java#L5) | Create the matching-path collection. |
| [6](Solution.java#L6) | Start at the root with an empty path and full target. |
| [7](Solution.java#L7) | Return every path collected by the helper. |
| [9](Solution.java#L9) | Carry the current node, remainder, shared path, and result. |
| [10](Solution.java#L10) | Stop if there is no node at this position. |
| [11](Solution.java#L11) | Add the current value to the path. |
| [12](Solution.java#L12) | Subtract it from the amount still needed. |
| [13](Solution.java#L13) | Require both a leaf and a zero remainder. |
| [14](Solution.java#L14) | Store a copy because the live path changes during search. |
| [15](Solution.java#L15) | Explore the left child with the updated remainder. |
| [16](Solution.java#L16) | Explore the right child with the same updated remainder. |
| [17](Solution.java#L17) | Remove this node's value before returning to the parent. |

Blank lines improve readability. A standalone closing brace ends the current block.

## Hinglish

### Question kya pooch raha hai?

Root se leaf tak ke sab paths return karo jinki node values ka sum targetSum hai. TreeNode LeetCode deta hai.

### Ye approach kyun?

Har branch mein path aur bacha target le jao. Matching leaf par path copy karo aur lautte waqt apni value hatao taaki sibling branch ko sahi prefix mile.

### Example step by step

Root 5, leaves 4 aur 2, target 9 par remainders 9→4→0 aur 9→4→2 hain. Sirf [5,4] answer hai.

### Time aur space

n nodes, height h aur output ki P values ke liye time O(n + P), working space O(h), output space O(P).

### Code line by line

| Java line | Is line ka kaam |
| --- | --- |
| [1](Solution.java#L1) | Java utility classes available karo. Jahan utilities use nahi hoti, wahaan ye import optional hai. |
| [3](Solution.java#L3) | Solution class define karo jise LeetCode call karta hai. |
| [4](Solution.java#L4) | Tree root aur target sum lo. |
| [5](Solution.java#L5) | Matching paths ki list banao. |
| [6](Solution.java#L6) | Root par khaali path aur full target se start karo. |
| [7](Solution.java#L7) | Helper ne jo paths collect kiye woh return karo. |
| [9](Solution.java#L9) | Helper mein current node, remainder, shared path aur result do. |
| [10](Solution.java#L10) | Is position par node nahi hai toh return karo. |
| [11](Solution.java#L11) | Current value path mein jodo. |
| [12](Solution.java#L12) | Bache target se current value ghatao. |
| [13](Solution.java#L13) | Check karo node leaf hai aur remainder zero hai. |
| [14](Solution.java#L14) | Copy save karo kyunki search mein original path badalta hai. |
| [15](Solution.java#L15) | Updated remainder ke saath left child explore karo. |
| [16](Solution.java#L16) | Usi updated remainder ke saath right child explore karo. |
| [17](Solution.java#L17) | Parent par lautne se pehle is node ki value path se hatao. |

Blank lines readability ke liye hain. Akeli closing brace current block band karti hai.
