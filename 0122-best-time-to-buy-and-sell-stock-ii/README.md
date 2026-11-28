# 122. Best Time to Buy and Sell Stock II

[LeetCode problem](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/description/) · [Java solution](Solution.java)

## English

### What the problem asks

Maximize total profit over repeated trades while holding at most one share at a time.

### Why this approach works

A trade's profit is the sum of its daily price changes. Capture every rise and skip each drop. Consecutive rises add up to the same profit as holding through them.

### Worked example

[7,1,5,3,6,4] has gains 4 and 3, giving 7.

### Time and space

O(n) time and O(1) space.

### Line-by-line walkthrough

| Java line | What it does |
| --- | --- |
| [1](Solution.java#L1) | Make Java utility classes available. This import is optional when no utilities are used. |
| [3](Solution.java#L3) | Define the Solution class LeetCode calls. |
| [4](Solution.java#L4) | Accept prices in day order. |
| [5](Solution.java#L5) | Start total profit at zero. |
| [6](Solution.java#L6) | Compare with the previous day and add only a positive difference. |
| [7](Solution.java#L7) | Return the total gained. |

Blank lines improve readability. A standalone closing brace ends the current block.

## Hinglish

### Question kya pooch raha hai?

Multiple trades karke total profit maximize karo aur ek time par zyada se zyada ek share hold karo.

### Ye approach kyun?

Ek trade ka profit daily price changes ka sum hai. Har rise ka gain lo aur drop skip karo. Lagataar rises ka total un dinon mein stock hold karne ke profit ke barabar hai.

### Example step by step

[7,1,5,3,6,4] mein gains 4 aur 3 hain. Answer 7 hai.

### Time aur space

Time O(n) aur space O(1).

### Code line by line

| Java line | Is line ka kaam |
| --- | --- |
| [1](Solution.java#L1) | Java utility classes available karo. Jahan utilities use nahi hoti, wahaan ye import optional hai. |
| [3](Solution.java#L3) | Solution class define karo jise LeetCode call karta hai. |
| [4](Solution.java#L4) | Prices din ke order mein lo. |
| [5](Solution.java#L5) | Total profit zero se start karo. |
| [6](Solution.java#L6) | Pichhle din se compare karo aur sirf positive difference jodo. |
| [7](Solution.java#L7) | Total gain return karo. |

Blank lines readability ke liye hain. Akeli closing brace current block band karti hai.
