# 773. Sliding Puzzle

[LeetCode problem](https://leetcode.com/problems/sliding-puzzle/description/) · [Java solution](Solution.java)

## English

### What the problem asks

On a 2-by-3 board, swap zero with a tile immediately above, below, left, or right. Return the fewest moves to reach [[1,2,3],[4,5,0]], or −1 if unreachable.

### Why this approach works

Treat each board as a state and each swap as one step. BFS visits states in increasing move count, so the first time it reaches the target is optimal.

### Worked example

[[1,2,3],[4,0,5]] becomes string 123405. Swapping positions 4 and 5 produces 123450 at distance one.

### Time and space

For R reachable states, O(R) time and space since each board has six cells and at most three neighbors. R is at most 6! on this fixed board.

### Line-by-line walkthrough

| Line | Java code | What it does |
| --- | --- | --- |
| [1](Solution.java#L1) | `import java.util.*;` | Make Java utility classes available. This import is optional when no utilities are used. |
| [3](Solution.java#L3) | `class Solution {` | Define the Solution class LeetCode calls. |
| [4](Solution.java#L4) | `public int slidingPuzzle(int[][] board) {` | Take the initial board. |
| [5](Solution.java#L5) | `int[][] neighbors={{1,3},{0,2,4},{1,5},{0,4},{1,3,5},{2,4}};` | List the legal swap destinations at each flat index, avoiding row wraparound. |
| [6](Solution.java#L6) | `StringBuilder start=new StringBuilder();` | Create a builder to encode the board compactly. |
| [7](Solution.java#L7) | `for(int[] row:board) for(int n:row) start.append(n);` | Append digits row by row so indices match the neighbor table. |
| [8](Solution.java#L8) | `Queue<String> queue=new ArrayDeque<>();` | Create a first-in, first-out queue for exploring states. |
| [9](Solution.java#L9) | `Set<String> seen=new HashSet<>();` | Create a set of states already discovered. |
| [10](Solution.java#L10) | `queue.add(start.toString());` | Queue the starting arrangement. |
| [11](Solution.java#L11) | `seen.add(start.toString());` | Mark the start seen so it cannot be added again. |
| [12](Solution.java#L12) | `for(int moves=0;!queue.isEmpty();moves++) {` | Increase the move count after each complete BFS level. |
| [13](Solution.java#L13) | `for(int remaining=queue.size();remaining>0;remaining--) {` | Process only states already waiting when the level begins. |
| [14](Solution.java#L14) | `String state=queue.remove();` | Remove the next board state to explore. |
| [15](Solution.java#L15) | `if(state.equals("123450")) return moves;` | Return the current move count if the board is solved. |
| [16](Solution.java#L16) | `int zero=state.indexOf('0');` | Find the index of the empty square. |
| [17](Solution.java#L17) | `for(int swap:neighbors[zero]) {` | Try each destination adjacent to zero. |
| [18](Solution.java#L18) | `char[] next=state.toCharArray();` | Copy the board into an editable character array for this move. |
| [19](Solution.java#L19) | `next[zero]=next[swap];` | Move the neighboring tile into the old blank position. |
| [20](Solution.java#L20) | `next[swap]='0';` | Set the neighbor's old position to zero to finish the swap. |
| [21](Solution.java#L21) | `String key=new String(next);` | Encode the changed board as a string for lookup. |
| [22](Solution.java#L22) | `if(seen.add(key)) queue.add(key);` | Queue it only when the set has never seen it before. |
| [26](Solution.java#L26) | `return -1;` | If all reachable states are exhausted, return −1. |

Blank lines improve readability. A standalone closing brace ends the current block.

## Hinglish

### Question kya pooch raha hai?

2-by-3 board par zero ko upar, neeche, left ya right ke adjacent tile se swap karo. [[1,2,3],[4,5,0]] tak minimum moves do. Nahi pahunch sakte toh −1.

### Ye approach kyun?

Har board ek state aur har swap ek step hai. BFS increasing move count mein states dekhta hai. Target pehli baar mile toh minimum moves mil gaye.

### Example step by step

[[1,2,3],[4,0,5]] se string 123405 banti hai. Positions 4 aur 5 swap karne par ek move mein 123450 milta hai.

### Time aur space

R reachable states ke liye time aur space O(R) hai. Board mein six cells aur maximum three neighbors hain. Fixed board par R zyada se zyada 6! hai.

### Code line by line

| Line | Java code | Is line ka kaam |
| --- | --- | --- |
| [1](Solution.java#L1) | `import java.util.*;` | Java utility classes available karo. Jahan utilities use nahi hoti, wahaan ye import optional hai. |
| [3](Solution.java#L3) | `class Solution {` | Solution class define karo jise LeetCode call karta hai. |
| [4](Solution.java#L4) | `public int slidingPuzzle(int[][] board) {` | Starting board lo. |
| [5](Solution.java#L5) | `int[][] neighbors={{1,3},{0,2,4},{1,5},{0,4},{1,3,5},{2,4}};` | Har flat index ke valid swap destinations likho. Row ke end se next row ke start par swap allowed nahi. |
| [6](Solution.java#L6) | `StringBuilder start=new StringBuilder();` | Board ki short string banane ke liye builder banao. |
| [7](Solution.java#L7) | `for(int[] row:board) for(int n:row) start.append(n);` | Digits row by row jodo taaki indices neighbor table se match karein. |
| [8](Solution.java#L8) | `Queue<String> queue=new ArrayDeque<>();` | States explore karne ke liye first-in, first-out queue banao. |
| [9](Solution.java#L9) | `Set<String> seen=new HashSet<>();` | Pehle se discovered states ke liye set banao. |
| [10](Solution.java#L10) | `queue.add(start.toString());` | Starting arrangement queue mein daalo. |
| [11](Solution.java#L11) | `seen.add(start.toString());` | Start ko seen mark karo taaki dobara add na ho. |
| [12](Solution.java#L12) | `for(int moves=0;!queue.isEmpty();moves++) {` | Har complete BFS level ke baad move count badhao. |
| [13](Solution.java#L13) | `for(int remaining=queue.size();remaining>0;remaining--) {` | Sirf level shuru hone ke waqt queue mein maujood states process karo. |
| [14](Solution.java#L14) | `String state=queue.remove();` | Agli board state queue se nikalo. |
| [15](Solution.java#L15) | `if(state.equals("123450")) return moves;` | Board solved hai toh current moves return karo. |
| [16](Solution.java#L16) | `int zero=state.indexOf('0');` | Khaali square, yani zero, ka index dhoondo. |
| [17](Solution.java#L17) | `for(int swap:neighbors[zero]) {` | Zero ke har adjacent destination ko try karo. |
| [18](Solution.java#L18) | `char[] next=state.toCharArray();` | Is move ke liye board ko editable character array mein copy karo. |
| [19](Solution.java#L19) | `next[zero]=next[swap];` | Neighbor tile ko purani blank position mein lao. |
| [20](Solution.java#L20) | `next[swap]='0';` | Swap complete karne ke liye neighbor ki old position mein zero rakho. |
| [21](Solution.java#L21) | `String key=new String(next);` | Changed board ko lookup ke liye string banao. |
| [22](Solution.java#L22) | `if(seen.add(key)) queue.add(key);` | State pehli baar mili hai toh queue mein daalo. |
| [26](Solution.java#L26) | `return -1;` | Saari reachable states dekhne ke baad target na mile toh −1 return karo. |

Blank lines readability ke liye hain. Akeli closing brace current block band karti hai.

## Complete Java solution

```java
import java.util.*;

class Solution {
    public int slidingPuzzle(int[][] board) {
        int[][] neighbors={{1,3},{0,2,4},{1,5},{0,4},{1,3,5},{2,4}};
        StringBuilder start=new StringBuilder();
        for(int[] row:board) for(int n:row) start.append(n);
        Queue<String> queue=new ArrayDeque<>();
        Set<String> seen=new HashSet<>();
        queue.add(start.toString());
        seen.add(start.toString());
        for(int moves=0;!queue.isEmpty();moves++) {
            for(int remaining=queue.size();remaining>0;remaining--) {
                String state=queue.remove();
                if(state.equals("123450")) return moves;
                int zero=state.indexOf('0');
                for(int swap:neighbors[zero]) {
                    char[] next=state.toCharArray();
                    next[zero]=next[swap];
                    next[swap]='0';
                    String key=new String(next);
                    if(seen.add(key)) queue.add(key);
                }
            }
        }
        return -1;
    }
}
```
