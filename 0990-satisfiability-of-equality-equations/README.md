# 990. Satisfiability of Equality Equations

[LeetCode problem](https://leetcode.com/problems/satisfiability-of-equality-equations/description/) · [Java solution](Solution.java)

## English

### What the problem asks

Each expression says two lowercase letter variables must be equal or different. Decide whether a consistent assignment of integers exists.

### Why this approach works

Equality is transitive, so process every equality first. Two letters in one group must get the same value. An inequality inside a group is impossible, and distinct values for different groups satisfy every remaining inequality.

### Worked example

With [a!=c, a==b, b==c], the equality pass puts a, b, c together. The inequality pass then returns false.

### Time and space

O(E) time and O(1) extra space for E equations, because there are only 26 letters.

### Line-by-line walkthrough

| Line | Java code | What it does |
| --- | --- | --- |
| [1](Solution.java#L1) | `import java.util.*;` | Make Java utility classes available. This import is optional when no utilities are used. |
| [3](Solution.java#L3) | `class Solution {` | Define the Solution class LeetCode calls. |
| [4](Solution.java#L4) | `int root(int[] p,int x) { return p[x]==x ? x : (p[x]=root(p,p[x])); }` | A self-parent is the root. Otherwise find the root recursively and store it directly to shorten later lookups. |
| [5](Solution.java#L5) | `public boolean equationsPossible(String[] equations) {` | Receive the list of equations. |
| [6](Solution.java#L6) | `int[] p=new int[26];` | Allocate one parent slot per lowercase letter. |
| [7](Solution.java#L7) | `for(int i=0;i<26;i++) p[i]=i;` | Make each letter its own root initially. |
| [8](Solution.java#L8) | `for(String e:equations) if(e.charAt(1)=='=')` | First scan all expressions and select equalities using the character at index one. |
| [9](Solution.java#L9) | `p[root(p,e.charAt(0)-'a')]=root(p,e.charAt(3)-'a');` | Subtract the character a to map letters to 0–25, then point the first group's root to the second group's root. |
| [10](Solution.java#L10) | `for(String e:equations) if(e.charAt(1)=='!' &&` | Scan again and consider only inequalities. |
| [11](Solution.java#L11) | `root(p,e.charAt(0)-'a')==root(p,e.charAt(3)-'a')) return false;` | If both letters have the same final root, their inequality contradicts the equalities. |
| [12](Solution.java#L12) | `return true;` | Return true after every inequality passes. |

Blank lines improve readability. A standalone closing brace ends the current block.

## Hinglish

### Question kya pooch raha hai?

Har expression kehta hai ki do lowercase letter variables equal ya different hone chahiye. Check karo sab rules satisfy karne wali integer assignment possible hai ya nahi.

### Ye approach kyun?

Equality chain se propagate hoti hai, isliye pehle saari equalities process karo. Ek group ke letters ko same value chahiye. Usi group mein inequality impossible hai. Alag groups ko alag values do toh baaki inequalities satisfy ho jaati hain.

### Example step by step

[a!=c, a==b, b==c] mein equality pass a, b, c ko saath rakhta hai. Inequality pass phir false return karta hai.

### Time aur space

E equations ke liye time O(E) aur extra space O(1) hai, kyunki sirf 26 letters hain.

### Code line by line

| Line | Java code | Is line ka kaam |
| --- | --- | --- |
| [1](Solution.java#L1) | `import java.util.*;` | Java utility classes available karo. Jahan utilities use nahi hoti, wahaan ye import optional hai. |
| [3](Solution.java#L3) | `class Solution {` | Solution class define karo jise LeetCode call karta hai. |
| [4](Solution.java#L4) | `int root(int[] p,int x) { return p[x]==x ? x : (p[x]=root(p,p[x])); }` | Khud ko point kare toh root mil gaya. Warna recursion se root dhoondo aur direct parent bana do taaki next lookup chhota ho. |
| [5](Solution.java#L5) | `public boolean equationsPossible(String[] equations) {` | Equations ki list lo. |
| [6](Solution.java#L6) | `int[] p=new int[26];` | Har lowercase letter ke liye ek parent slot banao. |
| [7](Solution.java#L7) | `for(int i=0;i<26;i++) p[i]=i;` | Shuru mein har letter apna root hai. |
| [8](Solution.java#L8) | `for(String e:equations) if(e.charAt(1)=='=')` | Pehle saare expressions scan karo aur index one ke character se equalities chuno. |
| [9](Solution.java#L9) | `p[root(p,e.charAt(0)-'a')]=root(p,e.charAt(3)-'a');` | Character a subtract karke letters ko 0–25 mein map karo. First group ka root second group ke root par point karao. |
| [10](Solution.java#L10) | `for(String e:equations) if(e.charAt(1)=='!' &&` | Dobara scan karo aur sirf inequalities dekho. |
| [11](Solution.java#L11) | `root(p,e.charAt(0)-'a')==root(p,e.charAt(3)-'a')) return false;` | Dono letters ka final root same hai toh inequality equalities se takraati hai. False return karo. |
| [12](Solution.java#L12) | `return true;` | Saari inequalities pass ho jaayein toh true return karo. |

Blank lines readability ke liye hain. Akeli closing brace current block band karti hai.

## Complete Java solution

```java
import java.util.*;

class Solution {
    int root(int[] p,int x) { return p[x]==x ? x : (p[x]=root(p,p[x])); }
    public boolean equationsPossible(String[] equations) {
        int[] p=new int[26];
        for(int i=0;i<26;i++) p[i]=i;
        for(String e:equations) if(e.charAt(1)=='=')
            p[root(p,e.charAt(0)-'a')]=root(p,e.charAt(3)-'a');
        for(String e:equations) if(e.charAt(1)=='!' &&
            root(p,e.charAt(0)-'a')==root(p,e.charAt(3)-'a')) return false;
        return true;
    }
}
```
