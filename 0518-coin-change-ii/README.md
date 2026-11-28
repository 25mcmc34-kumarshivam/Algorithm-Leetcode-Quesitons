# 518. Coin Change II

[LeetCode problem](https://leetcode.com/problems/coin-change-ii/description/) · [Java solution](Solution.java)

## English

### What the problem asks

Count combinations that add up to amount using unlimited coins of each distinct denomination. Different orders of the same coins count once.

### Why this approach works

Process one denomination at a time. Every new combination for a sum comes from a combination for sum minus coin with one extra current coin. Increasing sums allow repeated use of that coin.

### Worked example

For amount 4 with [1,2], coin 1 gives [1,1,1,1,1]. After processing coin 2, the table is [1,1,2,2,3]. The answer is 3.

### Time and space

O(c × A + A) time and O(A) space for c coins and amount A, with an array of length A+1.

### Line-by-line walkthrough

| Java line | What it does |
| --- | --- |
| [1](Solution.java#L1) | Make Java utility classes available. This import is optional when no utilities are used. |
| [3](Solution.java#L3) | Define the Solution class LeetCode calls. |
| [4](Solution.java#L4) | Receive the target amount and available denominations. |
| [5](Solution.java#L5) | Create a counter for each sum from zero through the target. |
| [6](Solution.java#L6) | There is one way to make zero, by picking no coins. |
| [7](Solution.java#L7) | Use each denomination as the outer loop so orderings are counted once. |
| [8](Solution.java#L8) | Start at the coin value. Keep earlier ways and add ways that use at least one current coin from the smaller sum. |
| [9](Solution.java#L9) | Read the number of combinations at the requested amount. |

Blank lines improve readability. A standalone closing brace ends the current block.

## Hinglish

### Question kya pooch raha hai?

Har distinct denomination ke unlimited coins se amount banane ke combinations gino. Same coins ka order badalne se naya combination nahi banta.

### Ye approach kyun?

Ek denomination ek baar mein process karo. Sum ka har naya combination sum minus coin wale combination mein current coin jod kar aata hai. Sum increasing order mein chalane se same coin repeat ho sakta hai.

### Example step by step

Amount 4 aur coins [1,2] mein coin 1 ke baad [1,1,1,1,1] banta hai. Coin 2 ke baad [1,1,2,2,3] milta hai. Answer 3.

### Time aur space

c coins aur amount A ke liye time O(c × A + A) aur space O(A) hai. Array ki length A+1 hai.

### Code line by line

| Java line | Is line ka kaam |
| --- | --- |
| [1](Solution.java#L1) | Java utility classes available karo. Jahan utilities use nahi hoti, wahaan ye import optional hai. |
| [3](Solution.java#L3) | Solution class define karo jise LeetCode call karta hai. |
| [4](Solution.java#L4) | Target amount aur denominations lo. |
| [5](Solution.java#L5) | Zero se target tak har sum ka counter banao. |
| [6](Solution.java#L6) | Zero banane ka ek way hai, koi coin mat lo. |
| [7](Solution.java#L7) | Denomination outer loop mein rakho taaki order badal kar same combination dobara count na ho. |
| [8](Solution.java#L8) | Coin value se start karo. Purane ways rakho aur smaller sum ke ways mein current coin jod kar naye ways add karo. |
| [9](Solution.java#L9) | Target amount ke combinations ka count return karo. |

Blank lines readability ke liye hain. Akeli closing brace current block band karti hai.
