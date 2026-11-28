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

| Java line | What it does |
| --- | --- |
| [1](Solution.java#L1) | Make Java utility classes available. This import is optional when no utilities are used. |
| [3](Solution.java#L3) | Define the Solution class LeetCode calls. |
| [4](Solution.java#L4) | Take start, destination, and allowed words. |
| [5](Solution.java#L5) | Index the dictionary in a set for quick lookup and removal. |
| [6](Solution.java#L6) | A missing destination makes the task impossible. |
| [7](Solution.java#L7) | Create a first-in, first-out queue for BFS. |
| [8](Solution.java#L8) | Start the search from the given beginning word. |
| [9](Solution.java#L9) | Remove the beginning word from unseen to avoid revisiting it. |
| [10](Solution.java#L10) | Start distance at one because the start word counts. |
| [11](Solution.java#L11) | Freeze this level's size so newly queued words wait until the next level. |
| [12](Solution.java#L12) | Take the next word from this level. |
| [13](Solution.java#L13) | Return the current shortest length when the destination is reached. |
| [14](Solution.java#L14) | Copy the word into an editable character array. |
| [15](Solution.java#L15) | Try changing each position in turn. |
| [16](Solution.java#L16) | Remember the position's original character. |
| [17](Solution.java#L17) | Try each lowercase replacement letter. |
| [18](Solution.java#L18) | Skip the original letter because it performs no change. |
| [19](Solution.java#L19) | Write the trial replacement into this position. |
| [20](Solution.java#L20) | Build the word represented by the current letters. |
| [21](Solution.java#L21) | Remove an allowed unseen word and queue it in one decision. |
| [23](Solution.java#L23) | Restore the original letter so the next position is the only change. |
| [27](Solution.java#L27) | If BFS runs out of words, return zero. |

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

| Java line | Is line ka kaam |
| --- | --- |
| [1](Solution.java#L1) | Java utility classes available karo. Jahan utilities use nahi hoti, wahaan ye import optional hai. |
| [3](Solution.java#L3) | Solution class define karo jise LeetCode call karta hai. |
| [4](Solution.java#L4) | Start, destination aur allowed words lo. |
| [5](Solution.java#L5) | Fast lookup aur removal ke liye dictionary set mein rakho. |
| [6](Solution.java#L6) | Destination dictionary mein nahi hai toh answer zero hai. |
| [7](Solution.java#L7) | BFS ke liye first-in, first-out queue banao. |
| [8](Solution.java#L8) | Given start word se search shuru karo. |
| [9](Solution.java#L9) | Begin word unseen se hatao taaki dobara visit na ho. |
| [10](Solution.java#L10) | Distance one se start karo kyunki start word bhi count hota hai. |
| [11](Solution.java#L11) | Current level ka size fix karo taaki naye words next level mein process hon. |
| [12](Solution.java#L12) | Is level ka agla word nikalo. |
| [13](Solution.java#L13) | Destination mile toh current shortest length return karo. |
| [14](Solution.java#L14) | Word ko editable character array mein copy karo. |
| [15](Solution.java#L15) | Har position ko ek ek karke change karke dekho. |
| [16](Solution.java#L16) | Position ka original character yaad rakho. |
| [17](Solution.java#L17) | Har lowercase replacement letter try karo. |
| [18](Solution.java#L18) | Original letter skip karo kyunki usse change nahi hota. |
| [19](Solution.java#L19) | Trial letter is position par likho. |
| [20](Solution.java#L20) | Current letters se candidate word banao. |
| [21](Solution.java#L21) | Allowed unseen word mile toh set se hatao aur queue mein daalo. |
| [23](Solution.java#L23) | Original letter wapas rakho taaki next trial mein sirf agli position badle. |
| [27](Solution.java#L27) | Queue khatam aur destination nahi mila toh zero return karo. |

Blank lines readability ke liye hain. Akeli closing brace current block band karti hai.
