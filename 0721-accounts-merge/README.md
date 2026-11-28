# 721. Accounts Merge

[LeetCode problem](https://leetcode.com/problems/accounts-merge/description/) · [Java solution](Solution.java)

## English

### What the problem asks

Merge accounts that share an email, including chains of shared emails. Names alone do not connect accounts. Return the name followed by unique sorted emails per merged group.

### Why this approach works

Give each account a representative. Every repeated email connects its current account to its first owner. The final representatives collect indirect connections as well.

### Worked example

[Ana,a@x], [Ana,b@x], [Ana,a@x,b@x] merge into [Ana,a@x,b@x]. A separate [Ana,z@x] stays separate.

### Time and space

With A accounts, E email occurrences and U unique emails, a conservative time bound is O(A + (E + U)A + U log(U+1)), ignoring string lengths. Path shortening lowers repeated find costs. Extra space is O(A + U).

### Line-by-line walkthrough

| Line | Java code | What it does |
| --- | --- | --- |
| [1](Solution.java#L1) | `import java.util.*;` | Import Java utility classes. This solution needs no utilities. |
| [3](Solution.java#L3) | `class Solution {` | Define the class LeetCode calls. |
| [4](Solution.java#L4) | `private int root(int[] parent,int x) {` | Find the representative of account x. |
| [5](Solution.java#L5) | `while(parent[x]!=x) {` | Walk upward until an account points to itself. |
| [6](Solution.java#L6) | `parent[x]=parent[parent[x]];` | Point directly to the grandparent to shorten future searches. |
| [7](Solution.java#L7) | `x=parent[x];` | Continue from the shortened parent. |
| [9](Solution.java#L9) | `return x;` | Return the root account index. |
| [11](Solution.java#L11) | `public List<List<String>> accountsMerge(List<List<String>> accounts) {` | Receive the account rows and return merged rows. |
| [12](Solution.java#L12) | `int[] parent=new int[accounts.size()];` | Allocate one parent index per account. |
| [13](Solution.java#L13) | `Map<String,Integer> owner=new HashMap<>();` | Map an email to the first account that mentioned it. |
| [14](Solution.java#L14) | `for(int i=0;i<parent.length;i++) parent[i]=i;` | Initially every account is its own group. |
| [15](Solution.java#L15) | `for(int i=0;i<parent.length;i++) {` | Scan all accounts for shared emails. |
| [16](Solution.java#L16) | `List<String> account=accounts.get(i);` | Read the current account row. |
| [17](Solution.java#L17) | `for(int j=1;j<account.size();j++) {` | Start at index one because index zero is the name. |
| [18](Solution.java#L18) | `Integer previous=owner.putIfAbsent(account.get(j),i);` | Record the first owner and retrieve the old owner if present. |
| [19](Solution.java#L19) | `if(previous!=null) parent[root(parent,i)]=root(parent,previous);` | For a repeated email, link the two groups through their roots. |
| [22](Solution.java#L22) | `Map<Integer,TreeSet<String>> groups=new HashMap<>();` | Map each final root to a sorted set of emails. |
| [23](Solution.java#L23) | `for(int i=0;i<parent.length;i++) groups.computeIfAbsent(root(parent,i),key -> new TreeSet<>());` | Initialize a set for every distinct final representative. |
| [24](Solution.java#L24) | `owner.forEach((email,i) -> groups.get(root(parent,i)).add(email));` | Send each unique email to its first owner's final group. |
| [25](Solution.java#L25) | `List<List<String>> result=new ArrayList<>();` | Create the list of merged accounts. |
| [26](Solution.java#L26) | `groups.forEach((i,emails) -> {` | Visit each root and its sorted emails. |
| [27](Solution.java#L27) | `List<String> merged=new ArrayList<>();` | Create an output row for this group. |
| [28](Solution.java#L28) | `merged.add(accounts.get(i).get(0));` | Put the representative's account name first. |
| [29](Solution.java#L29) | `merged.addAll(emails);` | Append the emails in the set's sorted order. |
| [30](Solution.java#L30) | `result.add(merged);` | Store the completed account row. |
| [31](Solution.java#L31) | `});` | End the action applied to each group. |
| [32](Solution.java#L32) | `return result;` | Return all merged account rows. |

Blank lines improve readability. A standalone closing brace ends the current block.

## Hinglish

### Question kya pooch raha hai?

Same email wale accounts merge karo, indirect email chains bhi. Sirf same name se accounts merge nahi hote. Har group mein name ke baad unique sorted emails do.

### Ye approach kyun?

Har account ka representative rakho. Repeat email current account aur first owner ko jodti hai. Final representative indirect connections ko bhi group karta hai.

### Example step by step

[Ana,a@x], [Ana,b@x], [Ana,a@x,b@x] ek group banate hain. [Ana,z@x] alag rehta hai.

### Time aur space

A accounts, E email occurrences aur U unique emails ke liye conservative time bound O(A + (E + U)A + U log(U+1)) hai, string lengths ko alag rakh kar. Path shortening repeated finds ko tez karti hai. Extra space O(A + U) hai.

### Code line by line

| Line | Java code | Is line ka kaam |
| --- | --- | --- |
| [1](Solution.java#L1) | `import java.util.*;` | Java utilities import karo. Is solution ko utilities ki zaroorat nahi hai. |
| [3](Solution.java#L3) | `class Solution {` | LeetCode jis class ko call karta hai use define karo. |
| [4](Solution.java#L4) | `private int root(int[] parent,int x) {` | Account x ka representative dhoondo. |
| [5](Solution.java#L5) | `while(parent[x]!=x) {` | Parents follow karo jab tak account khud ko point kare. |
| [6](Solution.java#L6) | `parent[x]=parent[parent[x]];` | Future search chhoti karne ke liye grandparent ko direct point karo. |
| [7](Solution.java#L7) | `x=parent[x];` | Shortened parent se aage badho. |
| [9](Solution.java#L9) | `return x;` | Root account ka index return karo. |
| [11](Solution.java#L11) | `public List<List<String>> accountsMerge(List<List<String>> accounts) {` | Account rows lo aur merged rows return karo. |
| [12](Solution.java#L12) | `int[] parent=new int[accounts.size()];` | Har account ke liye parent index allocate karo. |
| [13](Solution.java#L13) | `Map<String,Integer> owner=new HashMap<>();` | Email ko pehli baar mention karne wale account se map karo. |
| [14](Solution.java#L14) | `for(int i=0;i<parent.length;i++) parent[i]=i;` | Shuru mein har account apna group hai. |
| [15](Solution.java#L15) | `for(int i=0;i<parent.length;i++) {` | Shared emails ke liye saare accounts dekho. |
| [16](Solution.java#L16) | `List<String> account=accounts.get(i);` | Current account row lo. |
| [17](Solution.java#L17) | `for(int j=1;j<account.size();j++) {` | Index zero name hai, isliye emails index one se dekho. |
| [18](Solution.java#L18) | `Integer previous=owner.putIfAbsent(account.get(j),i);` | First owner store karo. Pehle se owner hai toh woh milega. |
| [19](Solution.java#L19) | `if(previous!=null) parent[root(parent,i)]=root(parent,previous);` | Repeated email par dono groups ko roots ke through jodo. |
| [22](Solution.java#L22) | `Map<Integer,TreeSet<String>> groups=new HashMap<>();` | Har final root ke saath sorted email set rakho. |
| [23](Solution.java#L23) | `for(int i=0;i<parent.length;i++) groups.computeIfAbsent(root(parent,i),key -> new TreeSet<>());` | Har distinct final representative ka set initialize karo. |
| [24](Solution.java#L24) | `owner.forEach((email,i) -> groups.get(root(parent,i)).add(email));` | Har unique email ko first owner ke final group mein daalo. |
| [25](Solution.java#L25) | `List<List<String>> result=new ArrayList<>();` | Merged accounts ki list banao. |
| [26](Solution.java#L26) | `groups.forEach((i,emails) -> {` | Har root aur uski sorted emails dekho. |
| [27](Solution.java#L27) | `List<String> merged=new ArrayList<>();` | Is group ki output row banao. |
| [28](Solution.java#L28) | `merged.add(accounts.get(i).get(0));` | Representative account ka name sabse pehle daalo. |
| [29](Solution.java#L29) | `merged.addAll(emails);` | Sorted set ke order mein emails jodo. |
| [30](Solution.java#L30) | `result.add(merged);` | Complete account row save karo. |
| [31](Solution.java#L31) | `});` | Har group ke liye chalne wala action yahan band hota hai. |
| [32](Solution.java#L32) | `return result;` | Saari merged rows return karo. |

Blank lines readability ke liye hain. Akeli closing brace current block band karti hai.

## Complete Java solution

```java
import java.util.*;

class Solution {
    private int root(int[] parent,int x) {
        while(parent[x]!=x) {
            parent[x]=parent[parent[x]];
            x=parent[x];
        }
        return x;
    }
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int[] parent=new int[accounts.size()];
        Map<String,Integer> owner=new HashMap<>();
        for(int i=0;i<parent.length;i++) parent[i]=i;
        for(int i=0;i<parent.length;i++) {
            List<String> account=accounts.get(i);
            for(int j=1;j<account.size();j++) {
                Integer previous=owner.putIfAbsent(account.get(j),i);
                if(previous!=null) parent[root(parent,i)]=root(parent,previous);
            }
        }
        Map<Integer,TreeSet<String>> groups=new HashMap<>();
        for(int i=0;i<parent.length;i++) groups.computeIfAbsent(root(parent,i),key -> new TreeSet<>());
        owner.forEach((email,i) -> groups.get(root(parent,i)).add(email));
        List<List<String>> result=new ArrayList<>();
        groups.forEach((i,emails) -> {
            List<String> merged=new ArrayList<>();
            merged.add(accounts.get(i).get(0));
            merged.addAll(emails);
            result.add(merged);
        });
        return result;
    }
}
```
