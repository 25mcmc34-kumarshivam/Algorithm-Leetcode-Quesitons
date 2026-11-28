# 23. Merge k Sorted Lists

[LeetCode problem](https://leetcode.com/problems/merge-k-sorted-lists/description/) · [Java solution](Solution.java)

## English

### What the problem asks

Merge sorted linked lists into one sorted list. LeetCode supplies ListNode.

### Why this approach works

The smallest remaining node must be one of the current list heads. A min-heap keeps those heads ready in value order.

### Worked example

With [1→4, 2→3], the heap starts with 1 and 2. Remove 1 and add 4, then remove 2 and add 3. Output is 1→2→3→4.

### Time and space

O(k + N log(k+1)) time, O(k) space for k lists and N nodes.

### Line-by-line walkthrough

| Java line | What it does |
| --- | --- |
| [1](Solution.java#L1) | Make Java utility classes available. This import is optional when no utilities are used. |
| [3](Solution.java#L3) | Define the Solution class LeetCode calls. |
| [4](Solution.java#L4) | Accept the array of list heads. |
| [5](Solution.java#L5) | Order the heap by node value so remove gives the smallest. |
| [6](Solution.java#L6) | Add heads of nonempty lists only. |
| [7](Solution.java#L7) | Create a placeholder head and put the tail there. |
| [8](Solution.java#L8) | Keep going while the heap contains a candidate. |
| [9](Solution.java#L9) | Take the smallest ready node. |
| [10](Solution.java#L10) | Queue its successor if present so that list stays represented. |
| [11](Solution.java#L11) | Attach the chosen node after the tail. |
| [12](Solution.java#L12) | Advance the tail to the new last node. |
| [14](Solution.java#L14) | Skip the placeholder and return the first real node, or null. |

Blank lines improve readability. A standalone closing brace ends the current block.

## Hinglish

### Question kya pooch raha hai?

Saari sorted linked lists ko mila kar ek sorted list return karo. ListNode LeetCode deta hai.

### Ye approach kyun?

Sabse chhota bacha node kisi list ka current head hoga. Min-heap heads ko value ke hisaab se ready rakhta hai.

### Example step by step

[1→4, 2→3] mein heap 1 aur 2 se shuru hota hai. 1 nikalo aur 4 daalo, phir 2 nikalo aur 3 daalo. Result 1→2→3→4 hai.

### Time aur space

k lists aur N nodes ke liye time O(k + N log(k+1)) aur space O(k).

### Code line by line

| Java line | Is line ka kaam |
| --- | --- |
| [1](Solution.java#L1) | Java utility classes available karo. Jahan utilities use nahi hoti, wahaan ye import optional hai. |
| [3](Solution.java#L3) | Solution class define karo jise LeetCode call karta hai. |
| [4](Solution.java#L4) | List heads ka array lo. |
| [5](Solution.java#L5) | Heap node value se order karo taaki smallest pehle nikle. |
| [6](Solution.java#L6) | Har nonempty list ka head daalo. |
| [7](Solution.java#L7) | Placeholder head banao aur tail wahaan rakho. |
| [8](Solution.java#L8) | Jab tak candidate hai, loop chalao. |
| [9](Solution.java#L9) | Sabse chhota ready node nikalo. |
| [10](Solution.java#L10) | Next node hai toh heap mein daalo taaki list ka agla candidate ready ho. |
| [11](Solution.java#L11) | Chosen node ko tail ke baad jodo. |
| [12](Solution.java#L12) | Tail ko naye last node par le jao. |
| [14](Solution.java#L14) | Placeholder chhod kar asli head return karo. List khaali hai toh null milega. |

Blank lines readability ke liye hain. Akeli closing brace current block band karti hai.
