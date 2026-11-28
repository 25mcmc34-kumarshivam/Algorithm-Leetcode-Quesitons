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

| Line | Java code | What it does |
| --- | --- | --- |
| [1](Solution.java#L1) | `import java.util.*;` | Make Java utility classes available. This import is optional when no utilities are used. |
| [3](Solution.java#L3) | `class Solution {` | Define the Solution class LeetCode calls. |
| [4](Solution.java#L4) | `public List<List<Integer>> pathSum(TreeNode root,int targetSum) {` | Accept the tree root and desired sum. |
| [5](Solution.java#L5) | `List<List<Integer>> result=new ArrayList<>();` | Create the matching-path collection. |
| [6](Solution.java#L6) | `visit(root,targetSum,new ArrayList<>(),result);` | Start at the root with an empty path and full target. |
| [7](Solution.java#L7) | `return result;` | Return every path collected by the helper. |
| [9](Solution.java#L9) | `private void visit(TreeNode node,int remaining,List<Integer> path,List<List<Integer>> result) {` | Carry the current node, remainder, shared path, and result. |
| [10](Solution.java#L10) | `if(node==null) return;` | Stop if there is no node at this position. |
| [11](Solution.java#L11) | `path.add(node.val);` | Add the current value to the path. |
| [12](Solution.java#L12) | `remaining-=node.val;` | Subtract it from the amount still needed. |
| [13](Solution.java#L13) | `if(node.left==null && node.right==null && remaining==0)` | Require both a leaf and a zero remainder. |
| [14](Solution.java#L14) | `result.add(new ArrayList<>(path));` | Store a copy because the live path changes during search. |
| [15](Solution.java#L15) | `visit(node.left,remaining,path,result);` | Explore the left child with the updated remainder. |
| [16](Solution.java#L16) | `visit(node.right,remaining,path,result);` | Explore the right child with the same updated remainder. |
| [17](Solution.java#L17) | `path.remove(path.size()-1);` | Remove this node's value before returning to the parent. |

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

| Line | Java code | Is line ka kaam |
| --- | --- | --- |
| [1](Solution.java#L1) | `import java.util.*;` | Java utility classes available karo. Jahan utilities use nahi hoti, wahaan ye import optional hai. |
| [3](Solution.java#L3) | `class Solution {` | Solution class define karo jise LeetCode call karta hai. |
| [4](Solution.java#L4) | `public List<List<Integer>> pathSum(TreeNode root,int targetSum) {` | Tree root aur target sum lo. |
| [5](Solution.java#L5) | `List<List<Integer>> result=new ArrayList<>();` | Matching paths ki list banao. |
| [6](Solution.java#L6) | `visit(root,targetSum,new ArrayList<>(),result);` | Root par khaali path aur full target se start karo. |
| [7](Solution.java#L7) | `return result;` | Helper ne jo paths collect kiye woh return karo. |
| [9](Solution.java#L9) | `private void visit(TreeNode node,int remaining,List<Integer> path,List<List<Integer>> result) {` | Helper mein current node, remainder, shared path aur result do. |
| [10](Solution.java#L10) | `if(node==null) return;` | Is position par node nahi hai toh return karo. |
| [11](Solution.java#L11) | `path.add(node.val);` | Current value path mein jodo. |
| [12](Solution.java#L12) | `remaining-=node.val;` | Bache target se current value ghatao. |
| [13](Solution.java#L13) | `if(node.left==null && node.right==null && remaining==0)` | Check karo node leaf hai aur remainder zero hai. |
| [14](Solution.java#L14) | `result.add(new ArrayList<>(path));` | Copy save karo kyunki search mein original path badalta hai. |
| [15](Solution.java#L15) | `visit(node.left,remaining,path,result);` | Updated remainder ke saath left child explore karo. |
| [16](Solution.java#L16) | `visit(node.right,remaining,path,result);` | Usi updated remainder ke saath right child explore karo. |
| [17](Solution.java#L17) | `path.remove(path.size()-1);` | Parent par lautne se pehle is node ki value path se hatao. |

Blank lines readability ke liye hain. Akeli closing brace current block band karti hai.

## Complete Java solution

```java
import java.util.*;

class Solution {
    public List<List<Integer>> pathSum(TreeNode root,int targetSum) {
        List<List<Integer>> result=new ArrayList<>();
        visit(root,targetSum,new ArrayList<>(),result);
        return result;
    }
    private void visit(TreeNode node,int remaining,List<Integer> path,List<List<Integer>> result) {
        if(node==null) return;
        path.add(node.val);
        remaining-=node.val;
        if(node.left==null && node.right==null && remaining==0)
            result.add(new ArrayList<>(path));
        visit(node.left,remaining,path,result);
        visit(node.right,remaining,path,result);
        path.remove(path.size()-1);
    }
}
```
