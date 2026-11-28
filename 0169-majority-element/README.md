# 169. Majority Element

[LeetCode problem](https://leetcode.com/problems/majority-element/description/) · [Java solution](Solution.java)

## English

### What the problem asks

Find the value that appears more than half the time. A majority is guaranteed.

### Why this approach works

Cancel pairs of different values. Each pair removes at most one majority occurrence and exactly one other occurrence when the majority is involved, so the majority survives all cancellations.

### Worked example

For [2,2,1,1,2], votes change as 1,2,1,0,1. The final candidate is 2.

### Time and space

O(n) time and O(1) space.

### Line-by-line walkthrough

| Java line | What it does |
| --- | --- |
| [1](Solution.java#L1) | Make Java utility classes available. This import is optional when no utilities are used. |
| [3](Solution.java#L3) | Define the Solution class LeetCode calls. |
| [4](Solution.java#L4) | Accept the input array. |
| [5](Solution.java#L5) | Start with no active votes. The initial candidate is a placeholder. |
| [6](Solution.java#L6) | Read each value once. |
| [7](Solution.java#L7) | When nothing is left after cancellation, choose the current number as candidate. |
| [8](Solution.java#L8) | A match adds one unmatched vote. A different value cancels one. |
| [10](Solution.java#L10) | Return the survivor. The majority guarantee makes a second pass unnecessary. |

Blank lines improve readability. A standalone closing brace ends the current block.

## Hinglish

### Question kya pooch raha hai?

Woh value dhoondo jo aadhe se zyada baar aati hai. Majority ka hona guaranteed hai.

### Ye approach kyun?

Alag values ke pairs cancel karo. Agar pair mein majority value hai toh uske saath ek other value bhi hat rahi hai. Isliye majority end tak bachegi.

### Example step by step

[2,2,1,1,2] par votes 1,2,1,0,1 hote hain. Final candidate 2 hai.

### Time aur space

Time O(n) aur space O(1).

### Code line by line

| Java line | Is line ka kaam |
| --- | --- |
| [1](Solution.java#L1) | Java utility classes available karo. Jahan utilities use nahi hoti, wahaan ye import optional hai. |
| [3](Solution.java#L3) | Solution class define karo jise LeetCode call karta hai. |
| [4](Solution.java#L4) | Input array lo. |
| [5](Solution.java#L5) | Votes zero se start karo. Initial candidate bas placeholder hai. |
| [6](Solution.java#L6) | Har value ek baar padho. |
| [7](Solution.java#L7) | Cancellation ke baad votes zero hain toh current number ko candidate banao. |
| [8](Solution.java#L8) | Match par ek vote badhao. Different value par ek vote cancel karo. |
| [10](Solution.java#L10) | Bacha candidate return karo. Majority guaranteed hai, isliye dobara count karne ki zaroorat nahi. |

Blank lines readability ke liye hain. Akeli closing brace current block band karti hai.
