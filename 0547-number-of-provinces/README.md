# 547. Number of Provinces

[LeetCode problem](https://leetcode.com/problems/number-of-provinces/description/) · [Java solution](Solution.java)

## English

### What the problem asks

The matrix marks direct city connections. Count groups where cities can reach each other through direct or indirect connections.

### Why this approach works

A DFS from an unseen city marks its entire connected group. Every future unseen starting city must belong to a different province.

### Worked example

If 0 links to 1, 1 links to 2, and 3 is isolated, starting at 0 marks 0, 1, and 2. Starting at 3 gives a second province.

### Time and space

O(n²) time for scanning one full row per city, O(n) space for seen flags and recursion.

### Line-by-line walkthrough

| Line | Java code | What it does |
| --- | --- | --- |
| [1](Solution.java#L1) | `import java.util.*;` | Import Java utility classes. This solution needs no utilities. |
| [3](Solution.java#L3) | `class Solution {` | Define the class LeetCode calls. |
| [4](Solution.java#L4) | `public int findCircleNum(int[][] isConnected) {` | Accept the connection matrix. |
| [5](Solution.java#L5) | `boolean[] seen=new boolean[isConnected.length];` | Keep a visited flag for every city. |
| [6](Solution.java#L6) | `int count=0;` | Start with zero provinces. |
| [7](Solution.java#L7) | `for(int i=0;i<seen.length;i++) {` | Check every city as a possible starting point. |
| [8](Solution.java#L8) | `if(seen[i]) continue;` | Skip cities reached by an earlier search. |
| [9](Solution.java#L9) | `count++;` | Count one new province for this unseen city. |
| [10](Solution.java#L10) | `visit(i,isConnected,seen);` | Mark every city reachable from it. |
| [12](Solution.java#L12) | `return count;` | Return the total number of provinces. |
| [14](Solution.java#L14) | `private void visit(int city,int[][] graph,boolean[] seen) {` | Pass the current city, matrix, and shared flags to DFS. |
| [15](Solution.java#L15) | `seen[city]=true;` | Mark before recursing so cycles cannot repeat the search. |
| [16](Solution.java#L16) | `for(int next=0;next<seen.length;next++)` | Scan each possible neighbor in this city's row. |
| [17](Solution.java#L17) | `if(graph[city][next]==1 && !seen[next]) visit(next,graph,seen);` | Follow a direct link only when its destination is unseen. |

Blank lines improve readability. A standalone closing brace ends the current block.

## Hinglish

### Question kya pooch raha hai?

Matrix direct city connections dikhati hai. Direct ya indirect route se ek doosre tak pahunchne wale cities ke groups gino.

### Ye approach kyun?

Unseen city se DFS uska poora connected group mark karta hai. Agli unseen starting city kisi doosri province mein hogi.

### Example step by step

Agar 0 se 1 aur 1 se 2 connected hain aur 3 alag hai, toh 0 se DFS 0,1,2 mark karega. 3 se doosri province milegi.

### Time aur space

Har city ki ek full row scan hoti hai, time O(n²) hai. Seen flags aur recursion ke liye O(n) space hai.

### Code line by line

| Line | Java code | Is line ka kaam |
| --- | --- | --- |
| [1](Solution.java#L1) | `import java.util.*;` | Java utilities import karo. Is solution ko utilities ki zaroorat nahi hai. |
| [3](Solution.java#L3) | `class Solution {` | LeetCode jis class ko call karta hai use define karo. |
| [4](Solution.java#L4) | `public int findCircleNum(int[][] isConnected) {` | Connection matrix lo. |
| [5](Solution.java#L5) | `boolean[] seen=new boolean[isConnected.length];` | Har city ke liye visited flag rakho. |
| [6](Solution.java#L6) | `int count=0;` | Province count zero se start karo. |
| [7](Solution.java#L7) | `for(int i=0;i<seen.length;i++) {` | Har city ko possible starting point ki tarah dekho. |
| [8](Solution.java#L8) | `if(seen[i]) continue;` | Jo city pehle reach ho chuki hai use skip karo. |
| [9](Solution.java#L9) | `count++;` | Is unseen city ke liye ek nayi province gino. |
| [10](Solution.java#L10) | `visit(i,isConnected,seen);` | Isse reachable saari cities mark karo. |
| [12](Solution.java#L12) | `return count;` | Provinces ka total count return karo. |
| [14](Solution.java#L14) | `private void visit(int city,int[][] graph,boolean[] seen) {` | DFS ko current city, matrix aur shared flags do. |
| [15](Solution.java#L15) | `seen[city]=true;` | Recursion se pehle mark karo taaki cycle mein repeat na ho. |
| [16](Solution.java#L16) | `for(int next=0;next<seen.length;next++)` | Is city ki row mein har possible neighbor dekho. |
| [17](Solution.java#L17) | `if(graph[city][next]==1 && !seen[next]) visit(next,graph,seen);` | Direct link follow karo agar destination abhi unseen hai. |

Blank lines readability ke liye hain. Akeli closing brace current block band karti hai.

## Complete Java solution

```java
import java.util.*;

class Solution {
    public int findCircleNum(int[][] isConnected) {
        boolean[] seen=new boolean[isConnected.length];
        int count=0;
        for(int i=0;i<seen.length;i++) {
            if(seen[i]) continue;
            count++;
            visit(i,isConnected,seen);
        }
        return count;
    }
    private void visit(int city,int[][] graph,boolean[] seen) {
        seen[city]=true;
        for(int next=0;next<seen.length;next++)
            if(graph[city][next]==1 && !seen[next]) visit(next,graph,seen);
    }
}
```
