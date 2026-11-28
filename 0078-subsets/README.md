# 78. Subsets

[LeetCode problem](https://leetcode.com/problems/subsets/description/) · [Java solution](Solution.java)

## English

### What the problem asks

Return all subsets of the distinct input numbers, including the empty subset. Any output order works.

### Why this approach works

Each new number doubles the choices. Keep the old subsets and make one copy of each with the new number appended. Distinct numbers keep these two groups separate.

### Worked example

For [1,2], start with [[]]. Add [1], then add [2] and [1,2].

### Time and space

O(n × 2ⁿ) time and output space, with O(1) bookkeeping outside the output.

### Line-by-line walkthrough

| Line | Java code | What it does |
| --- | --- | --- |
| [1](Solution.java#L1) | `import java.util.*;` | Make Java utility classes available. This import is optional when no utilities are used. |
| [3](Solution.java#L3) | `class Solution {` | Define the Solution class LeetCode calls. |
| [4](Solution.java#L4) | `public List<List<Integer>> subsets(int[] nums) {` | Receive the input and return lists of integers. |
| [5](Solution.java#L5) | `List<List<Integer>> result=new ArrayList<>();` | Create the list of subsets. |
| [6](Solution.java#L6) | `result.add(new ArrayList<>());` | Seed the answer with the empty subset. |
| [7](Solution.java#L7) | `for(int n:nums) {` | Process one new number at a time. |
| [8](Solution.java#L8) | `int size=result.size();` | Save the old size so newly added subsets stay out of this round. |
| [9](Solution.java#L9) | `for(int i=0;i<size;i++) {` | Loop over the old subsets only. |
| [10](Solution.java#L10) | `List<Integer> next=new ArrayList<>(result.get(i));` | Copy this subset to keep the old one intact. |
| [11](Solution.java#L11) | `next.add(n);` | Put the current number in the copy. |
| [12](Solution.java#L12) | `result.add(next);` | Save the new subset. |
| [15](Solution.java#L15) | `return result;` | Return all constructed subsets. |

Blank lines improve readability. A standalone closing brace ends the current block.

## Hinglish

### Question kya pooch raha hai?

Distinct numbers ke saare subsets return karo. Khaali subset bhi chahiye aur output order koi bhi ho sakta hai.

### Ye approach kyun?

Har naya number choices double karta hai. Purane subsets rakho aur har ek ki copy mein naya number jodo. Distinct numbers ki wajah se dono groups alag hain.

### Example step by step

[1,2] ke liye [[]] se shuru karo. [1] jodo, phir [2] aur [1,2] jodo.

### Time aur space

Time aur output space O(n × 2ⁿ) hain. Output ke alawa bookkeeping O(1) hai.

### Code line by line

| Line | Java code | Is line ka kaam |
| --- | --- | --- |
| [1](Solution.java#L1) | `import java.util.*;` | Java utility classes available karo. Jahan utilities use nahi hoti, wahaan ye import optional hai. |
| [3](Solution.java#L3) | `class Solution {` | Solution class define karo jise LeetCode call karta hai. |
| [4](Solution.java#L4) | `public List<List<Integer>> subsets(int[] nums) {` | Input lo aur integers ki lists return karo. |
| [5](Solution.java#L5) | `List<List<Integer>> result=new ArrayList<>();` | Subsets ki list banao. |
| [6](Solution.java#L6) | `result.add(new ArrayList<>());` | Answer mein shuru mein khaali subset daalo. |
| [7](Solution.java#L7) | `for(int n:nums) {` | Ek baar mein ek naya number process karo. |
| [8](Solution.java#L8) | `int size=result.size();` | Purana size save karo taaki is round mein naye subsets dobara process na hon. |
| [9](Solution.java#L9) | `for(int i=0;i<size;i++) {` | Sirf purane subsets par loop chalao. |
| [10](Solution.java#L10) | `List<Integer> next=new ArrayList<>(result.get(i));` | Subset copy karo taaki purana subset waise hi rahe. |
| [11](Solution.java#L11) | `next.add(n);` | Copy mein current number jodo. |
| [12](Solution.java#L12) | `result.add(next);` | Naya subset save karo. |
| [15](Solution.java#L15) | `return result;` | Banaye gaye saare subsets return karo. |

Blank lines readability ke liye hain. Akeli closing brace current block band karti hai.

## Complete Java solution

```java
import java.util.*;

class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result=new ArrayList<>();
        result.add(new ArrayList<>());
        for(int n:nums) {
            int size=result.size();
            for(int i=0;i<size;i++) {
                List<Integer> next=new ArrayList<>(result.get(i));
                next.add(n);
                result.add(next);
            }
        }
        return result;
    }
}
```
