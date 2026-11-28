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

| Java line | What it does |
| --- | --- |
| [1](Solution.java#L1) | Import Java utility classes. This solution needs no utilities. |
| [3](Solution.java#L3) | Define the class LeetCode calls. |
| [4](Solution.java#L4) | Find the representative of account x. |
| [5](Solution.java#L5) | Walk upward until an account points to itself. |
| [6](Solution.java#L6) | Point directly to the grandparent to shorten future searches. |
| [7](Solution.java#L7) | Continue from the shortened parent. |
| [9](Solution.java#L9) | Return the root account index. |
| [11](Solution.java#L11) | Receive the account rows and return merged rows. |
| [12](Solution.java#L12) | Allocate one parent index per account. |
| [13](Solution.java#L13) | Map an email to the first account that mentioned it. |
| [14](Solution.java#L14) | Initially every account is its own group. |
| [15](Solution.java#L15) | Scan all accounts for shared emails. |
| [16](Solution.java#L16) | Read the current account row. |
| [17](Solution.java#L17) | Start at index one because index zero is the name. |
| [18](Solution.java#L18) | Record the first owner and retrieve the old owner if present. |
| [19](Solution.java#L19) | For a repeated email, link the two groups through their roots. |
| [22](Solution.java#L22) | Map each final root to a sorted set of emails. |
| [23](Solution.java#L23) | Initialize a set for every distinct final representative. |
| [24](Solution.java#L24) | Send each unique email to its first owner's final group. |
| [25](Solution.java#L25) | Create the list of merged accounts. |
| [26](Solution.java#L26) | Visit each root and its sorted emails. |
| [27](Solution.java#L27) | Create an output row for this group. |
| [28](Solution.java#L28) | Put the representative's account name first. |
| [29](Solution.java#L29) | Append the emails in the set's sorted order. |
| [30](Solution.java#L30) | Store the completed account row. |
| [31](Solution.java#L31) | End the action applied to each group. |
| [32](Solution.java#L32) | Return all merged account rows. |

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

| Java line | Is line ka kaam |
| --- | --- |
| [1](Solution.java#L1) | Java utilities import karo. Is solution ko utilities ki zaroorat nahi hai. |
| [3](Solution.java#L3) | LeetCode jis class ko call karta hai use define karo. |
| [4](Solution.java#L4) | Account x ka representative dhoondo. |
| [5](Solution.java#L5) | Parents follow karo jab tak account khud ko point kare. |
| [6](Solution.java#L6) | Future search chhoti karne ke liye grandparent ko direct point karo. |
| [7](Solution.java#L7) | Shortened parent se aage badho. |
| [9](Solution.java#L9) | Root account ka index return karo. |
| [11](Solution.java#L11) | Account rows lo aur merged rows return karo. |
| [12](Solution.java#L12) | Har account ke liye parent index allocate karo. |
| [13](Solution.java#L13) | Email ko pehli baar mention karne wale account se map karo. |
| [14](Solution.java#L14) | Shuru mein har account apna group hai. |
| [15](Solution.java#L15) | Shared emails ke liye saare accounts dekho. |
| [16](Solution.java#L16) | Current account row lo. |
| [17](Solution.java#L17) | Index zero name hai, isliye emails index one se dekho. |
| [18](Solution.java#L18) | First owner store karo. Pehle se owner hai toh woh milega. |
| [19](Solution.java#L19) | Repeated email par dono groups ko roots ke through jodo. |
| [22](Solution.java#L22) | Har final root ke saath sorted email set rakho. |
| [23](Solution.java#L23) | Har distinct final representative ka set initialize karo. |
| [24](Solution.java#L24) | Har unique email ko first owner ke final group mein daalo. |
| [25](Solution.java#L25) | Merged accounts ki list banao. |
| [26](Solution.java#L26) | Har root aur uski sorted emails dekho. |
| [27](Solution.java#L27) | Is group ki output row banao. |
| [28](Solution.java#L28) | Representative account ka name sabse pehle daalo. |
| [29](Solution.java#L29) | Sorted set ke order mein emails jodo. |
| [30](Solution.java#L30) | Complete account row save karo. |
| [31](Solution.java#L31) | Har group ke liye chalne wala action yahan band hota hai. |
| [32](Solution.java#L32) | Saari merged rows return karo. |

Blank lines readability ke liye hain. Akeli closing brace current block band karti hai.
