# 51. N-Queens

[LeetCode problem](https://leetcode.com/problems/n-queens/description/) · [Java solution](Solution.java)

## English

### What the problem asks

Return every placement of n queens on an n-by-n board where no two share a row, column, or diagonal. Use Q for queens and dots for empty squares.

### Why this approach works

Place one queen per row and track occupied columns and diagonals. Once a branch is explored, undo its placement so the next column gets a clean try.

### Worked example

For n = 4, columns [1,3,0,2] produce .Q.., ...Q, Q..., ..Q. Save those rows and resume searching.

### Time and space

O(n × n! + S × n²) upper-bound time, O(n²) working space, plus S output boards.

### Line-by-line walkthrough

| Java line | What it does |
| --- | --- |
| [1](Solution.java#L1) | Make Java utility classes available. This import is optional when no utilities are used. |
| [3](Solution.java#L3) | Define the Solution class LeetCode calls. |
| [4](Solution.java#L4) | Receive n and return a list of boards, each represented by strings. |
| [5](Solution.java#L5) | Create storage for finished boards. |
| [6](Solution.java#L6) | Allocate the board rows and columns. |
| [7](Solution.java#L7) | Fill each square with a dot. |
| [8](Solution.java#L8) | Start at row zero with clear flags. Each diagonal direction has 2n−1 possible indices. |
| [9](Solution.java#L9) | Return every saved board. |
| [11](Solution.java#L11) | Carry the board, row, three sets of flags, and answer list. |
| [12](Solution.java#L12) | Read the board size for loop bounds and diagonal offsets. |
| [13](Solution.java#L13) | Reaching row n means every queen has been placed. |
| [14](Solution.java#L14) | Start a fresh board snapshot. |
| [15](Solution.java#L15) | Copy each mutable character row into a string. |
| [16](Solution.java#L16) | Store the finished snapshot. |
| [17](Solution.java#L17) | End this completed recursive branch. |
| [19](Solution.java#L19) | Try all column choices in the current row. |
| [20](Solution.java#L20) | A diagonal shares row−col or row+col. Add n−1 to row−col to make it nonnegative. |
| [21](Solution.java#L21) | Skip the square if its column or either diagonal is occupied. |
| [22](Solution.java#L22) | Mark the three attack directions occupied. |
| [23](Solution.java#L23) | Place the queen on the board. |
| [24](Solution.java#L24) | Search for the next queen in the next row. |
| [25](Solution.java#L25) | Undo the queen placement on return. |
| [26](Solution.java#L26) | Clear the flags so other branches can reuse those positions. |

Blank lines improve readability. A standalone closing brace ends the current block.

## Hinglish

### Question kya pooch raha hai?

n-by-n board par n queens ki saari valid placements do. Do queens ki row, column ya diagonal same nahi honi chahiye. Queen ke liye Q aur khaali square ke liye dot use karo.

### Ye approach kyun?

Har row mein ek queen rakho. Occupied columns aur diagonals ka record rakho. Ek branch explore ho jaye toh placement hatao taaki agla column try kar sako.

### Example step by step

n = 4 par columns [1,3,0,2] se .Q.., ...Q, Q..., ..Q. milta hai. Rows save karke search continue karo.

### Time aur space

Upper bound time O(n × n! + S × n²) hai. Working space O(n²) aur S answer boards alag hain.

### Code line by line

| Java line | Is line ka kaam |
| --- | --- |
| [1](Solution.java#L1) | Java utility classes available karo. Jahan utilities use nahi hoti, wahaan ye import optional hai. |
| [3](Solution.java#L3) | Solution class define karo jise LeetCode call karta hai. |
| [4](Solution.java#L4) | n lo aur boards ki list return karo. Har board strings ki list hai. |
| [5](Solution.java#L5) | Complete boards store karne ke liye list banao. |
| [6](Solution.java#L6) | Board ke rows aur columns allocate karo. |
| [7](Solution.java#L7) | Har square mein dot bharo. |
| [8](Solution.java#L8) | Row zero aur clear flags se start karo. Har diagonal direction mein 2n−1 indices hain. |
| [9](Solution.java#L9) | Saare saved boards return karo. |
| [11](Solution.java#L11) | Helper mein board, row, teen flag arrays aur answer list do. |
| [12](Solution.java#L12) | Bounds aur diagonal offset ke liye board size lo. |
| [13](Solution.java#L13) | Row n aane ka matlab saari queens lag gayi hain. |
| [14](Solution.java#L14) | Board ki nayi snapshot list banao. |
| [15](Solution.java#L15) | Har mutable character row ko string mein copy karo. |
| [16](Solution.java#L16) | Complete snapshot save karo. |
| [17](Solution.java#L17) | Ye complete recursive branch khatam karo. |
| [19](Solution.java#L19) | Current row ke saare columns try karo. |
| [20](Solution.java#L20) | Ek diagonal par row−col same hai aur doosri par row+col. row−col ko nonnegative banane ke liye n−1 jodo. |
| [21](Solution.java#L21) | Column ya koi diagonal occupied hai toh square skip karo. |
| [22](Solution.java#L22) | Teeno flags occupied mark karo. |
| [23](Solution.java#L23) | Board par queen rakho. |
| [24](Solution.java#L24) | Agli queen agli row mein search karo. |
| [25](Solution.java#L25) | Recursion se laut kar queen hatao. |
| [26](Solution.java#L26) | Flags clear karo taaki doosri branches positions use kar saken. |

Blank lines readability ke liye hain. Akeli closing brace current block band karti hai.
