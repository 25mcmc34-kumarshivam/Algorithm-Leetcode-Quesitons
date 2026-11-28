# 127. Word Ladder

[LeetCode problem](https://leetcode.com/problems/word-ladder/description/) · [Java solution](Solution.java)

## English

### What the problem asks

Change one letter at a time from beginWord to endWord. Every word after the start must be in the dictionary. Return the shortest sequence length, counting both endpoints, or zero.

### Why this approach works

Treat words as positions and one-letter changes as edges. BFS checks all words equally far from the start before going farther. Mark a word when queued so it gets processed once.

### Worked example

With dictionary [hot,dot,dog,lot,log,cog], BFS can find hit→hot→dot→dog→cog. The result is 5 words.

### Time and space

At most O(26NL²) expected time and O(N + L) extra space for N dictionary words of length L, storing references to dictionary strings.

### Line-by-line walkthrough

| Line | Java code | What it does |
| --- | --- | --- |
| [1](Solution.java#L1) | `import java.util.*;` | Make Java utility classes available. This import is optional when no utilities are used. |
| [3](Solution.java#L3) | `class Solution {` | Define the Solution class LeetCode calls. |
| [4](Solution.java#L4) | `public int ladderLength(String beginWord,String endWord,List<String> wordList) {` | Take start, destination, and allowed words. |
| [5](Solution.java#L5) | `Set<String> unseen=new HashSet<>(wordList);` | Index the dictionary in a set for quick lookup and removal. |
| [6](Solution.java#L6) | `if(!unseen.contains(endWord)) return 0;` | A missing destination makes the task impossible. |
| [7](Solution.java#L7) | `Queue<String> queue=new ArrayDeque<>();` | Create a first-in, first-out queue for BFS. |
| [8](Solution.java#L8) | `queue.add(beginWord);` | Start the search from the given beginning word. |
| [9](Solution.java#L9) | `unseen.remove(beginWord);` | Remove the beginning word from unseen to avoid revisiting it. |
| [10](Solution.java#L10) | `for(int distance=1;!queue.isEmpty();distance++) {` | Start distance at one because the start word counts. |
| [11](Solution.java#L11) | `for(int remaining=queue.size();remaining>0;remaining--) {` | Freeze this level's size so newly queued words wait until the next level. |
| [12](Solution.java#L12) | `String word=queue.remove();` | Take the next word from this level. |
| [13](Solution.java#L13) | `if(word.equals(endWord)) return distance;` | Return the current shortest length when the destination is reached. |
| [14](Solution.java#L14) | `char[] chars=word.toCharArray();` | Copy the word into an editable character array. |
| [15](Solution.java#L15) | `for(int i=0;i<chars.length;i++) {` | Try changing each position in turn. |
| [16](Solution.java#L16) | `char original=chars[i];` | Remember the position's original character. |
| [17](Solution.java#L17) | `for(char c='a';c<='z';c++) {` | Try each lowercase replacement letter. |
| [18](Solution.java#L18) | `if(c==original) continue;` | Skip the original letter because it performs no change. |
| [19](Solution.java#L19) | `chars[i]=c;` | Write the trial replacement into this position. |
| [20](Solution.java#L20) | `String next=new String(chars);` | Build the word represented by the current letters. |
| [21](Solution.java#L21) | `if(unseen.remove(next)) queue.add(next);` | Remove an allowed unseen word and queue it in one decision. |
| [23](Solution.java#L23) | `chars[i]=original;` | Restore the original letter so the next position is the only change. |
| [27](Solution.java#L27) | `return 0;` | If BFS runs out of words, return zero. |

Blank lines improve readability. A standalone closing brace ends the current block.

## Hinglish

### Question kya pooch raha hai?

beginWord se endWord tak ek baar mein ek letter badlo. Start ke baad har word dictionary mein hona chahiye. Shortest sequence ki length do, dono endpoints gin kar. Path nahi hai toh zero.

### Ye approach kyun?

Words ko positions aur one-letter changes ko edges samjho. BFS pehle same distance wale saare words dekhta hai. Word queue mein daalte hi mark karo taaki woh ek baar process ho.

### Example step by step

Dictionary [hot,dot,dog,lot,log,cog] se BFS hit→hot→dot→dog→cog paa sakta hai. Answer 5 words hai.

### Time aur space

N dictionary words aur length L ke liye expected time O(26NL²) aur extra space O(N + L) hai. Dictionary words ke references store hote hain.

### Code line by line

| Line | Java code | Is line ka kaam |
| --- | --- | --- |
| [1](Solution.java#L1) | `import java.util.*;` | Java utility classes available karo. Jahan utilities use nahi hoti, wahaan ye import optional hai. |
| [3](Solution.java#L3) | `class Solution {` | Solution class define karo jise LeetCode call karta hai. |
| [4](Solution.java#L4) | `public int ladderLength(String beginWord,String endWord,List<String> wordList) {` | Start, destination aur allowed words lo. |
| [5](Solution.java#L5) | `Set<String> unseen=new HashSet<>(wordList);` | Fast lookup aur removal ke liye dictionary set mein rakho. |
| [6](Solution.java#L6) | `if(!unseen.contains(endWord)) return 0;` | Destination dictionary mein nahi hai toh answer zero hai. |
| [7](Solution.java#L7) | `Queue<String> queue=new ArrayDeque<>();` | BFS ke liye first-in, first-out queue banao. |
| [8](Solution.java#L8) | `queue.add(beginWord);` | Given start word se search shuru karo. |
| [9](Solution.java#L9) | `unseen.remove(beginWord);` | Begin word unseen se hatao taaki dobara visit na ho. |
| [10](Solution.java#L10) | `for(int distance=1;!queue.isEmpty();distance++) {` | Distance one se start karo kyunki start word bhi count hota hai. |
| [11](Solution.java#L11) | `for(int remaining=queue.size();remaining>0;remaining--) {` | Current level ka size fix karo taaki naye words next level mein process hon. |
| [12](Solution.java#L12) | `String word=queue.remove();` | Is level ka agla word nikalo. |
| [13](Solution.java#L13) | `if(word.equals(endWord)) return distance;` | Destination mile toh current shortest length return karo. |
| [14](Solution.java#L14) | `char[] chars=word.toCharArray();` | Word ko editable character array mein copy karo. |
| [15](Solution.java#L15) | `for(int i=0;i<chars.length;i++) {` | Har position ko ek ek karke change karke dekho. |
| [16](Solution.java#L16) | `char original=chars[i];` | Position ka original character yaad rakho. |
| [17](Solution.java#L17) | `for(char c='a';c<='z';c++) {` | Har lowercase replacement letter try karo. |
| [18](Solution.java#L18) | `if(c==original) continue;` | Original letter skip karo kyunki usse change nahi hota. |
| [19](Solution.java#L19) | `chars[i]=c;` | Trial letter is position par likho. |
| [20](Solution.java#L20) | `String next=new String(chars);` | Current letters se candidate word banao. |
| [21](Solution.java#L21) | `if(unseen.remove(next)) queue.add(next);` | Allowed unseen word mile toh set se hatao aur queue mein daalo. |
| [23](Solution.java#L23) | `chars[i]=original;` | Original letter wapas rakho taaki next trial mein sirf agli position badle. |
| [27](Solution.java#L27) | `return 0;` | Queue khatam aur destination nahi mila toh zero return karo. |

Blank lines readability ke liye hain. Akeli closing brace current block band karti hai.

## Complete Java solution

```java
import java.util.*;

class Solution {
    public int ladderLength(String beginWord,String endWord,List<String> wordList) {
        Set<String> unseen=new HashSet<>(wordList);
        if(!unseen.contains(endWord)) return 0;
        Queue<String> queue=new ArrayDeque<>();
        queue.add(beginWord);
        unseen.remove(beginWord);
        for(int distance=1;!queue.isEmpty();distance++) {
            for(int remaining=queue.size();remaining>0;remaining--) {
                String word=queue.remove();
                if(word.equals(endWord)) return distance;
                char[] chars=word.toCharArray();
                for(int i=0;i<chars.length;i++) {
                    char original=chars[i];
                    for(char c='a';c<='z';c++) {
                        if(c==original) continue;
                        chars[i]=c;
                        String next=new String(chars);
                        if(unseen.remove(next)) queue.add(next);
                    }
                    chars[i]=original;
                }
            }
        }
        return 0;
    }
}
```
