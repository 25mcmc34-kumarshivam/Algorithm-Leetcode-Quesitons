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

| Java line | What it does |
| --- | --- |
| [1](Solution.java#L1) | Make Java utility classes available. This import is optional when no utilities are used. |
| [3](Solution.java#L3) | Define the Solution class LeetCode calls. |
| [4](Solution.java#L4) | Take the source word and the target word. |
| [5](Solution.java#L5) | Allocate a cell for every target prefix length including zero. |
| [6](Solution.java#L6) | An empty source takes j insertions to form j characters. |
| [7](Solution.java#L7) | Extend the source prefix by one character each round. |
| [8](Solution.java#L8) | Save the old column-zero value for the first diagonal. |
| [9](Solution.java#L9) | A source of length i takes i deletions to become empty. |
| [10](Solution.java#L10) | Process target prefixes from left to right. |
| [11](Solution.java#L11) | Save the old value above before this cell changes. |
| [12](Solution.java#L12) | If the last characters match, reuse the diagonal cost. |
| [13](Solution.java#L13) | Otherwise add one to the cheapest neighbor. Diagonal replaces, above deletes, and left inserts. |
| [14](Solution.java#L14) | Carry the old above value forward as the next diagonal. |
| [17](Solution.java#L17) | Return the cost for both full words. |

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

| Java line | Is line ka kaam |
| --- | --- |
| [1](Solution.java#L1) | Java utility classes available karo. Jahan utilities use nahi hoti, wahaan ye import optional hai. |
| [3](Solution.java#L3) | Solution class define karo jise LeetCode call karta hai. |
| [4](Solution.java#L4) | Source aur target word lo. |
| [5](Solution.java#L5) | Target ki har prefix length ke liye cell banao, zero ke liye bhi. |
| [6](Solution.java#L6) | Khaali source se j characters banane ko j insertions chahiye. |
| [7](Solution.java#L7) | Har round mein source prefix ek character bada karo. |
| [8](Solution.java#L8) | Purana column-zero value pehle diagonal ke liye save karo. |
| [9](Solution.java#L9) | Length i ke source ko khaali karne mein i deletions chahiye. |
| [10](Solution.java#L10) | Target prefixes left se right process karo. |
| [11](Solution.java#L11) | Cell change hone se pehle purana upar wala value save karo. |
| [12](Solution.java#L12) | Last characters match hain toh diagonal cost use karo. |
| [13](Solution.java#L13) | Warna cheapest neighbor mein ek jodo. Diagonal replace, upar delete aur left insert hai. |
| [14](Solution.java#L14) | Purane upar wale value ko next diagonal banao. |
| [17](Solution.java#L17) | Dono full words ki cost return karo. |

Blank lines readability ke liye hain. Akeli closing brace current block band karti hai.
