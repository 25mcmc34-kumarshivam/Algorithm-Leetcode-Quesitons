# 435. Non-overlapping Intervals

[LeetCode problem](https://leetcode.com/problems/non-overlapping-intervals/description/) · [Java solution](Solution.java)

## English

### What the problem asks

Remove the fewest intervals so that the rest do not overlap. Touching endpoints are allowed.

### Why this approach works

Keeping the most intervals minimizes removals. Choose the earliest-finishing compatible interval because it leaves at least as much room for future choices as any later-finishing choice.

### Worked example

For [[1,3],[2,4],[3,5]], keep [1,3], remove [2,4], then keep [3,5]. The answer is 1.

### Time and space

O(n log n) time and O(n) worst-case auxiliary space for Java's object-array sort.

### Line-by-line walkthrough

| Line | Java code | What it does |
| --- | --- | --- |
| [1](Solution.java#L1) | `import java.util.*;` | Make Java utility classes available. This import is optional when no utilities are used. |
| [3](Solution.java#L3) | `class Solution {` | Define the Solution class LeetCode calls. |
| [4](Solution.java#L4) | `public int eraseOverlapIntervals(int[][] intervals) {` | Take the array of start/end pairs. |
| [5](Solution.java#L5) | `Arrays.sort(intervals,Comparator.comparingInt(interval -> interval[1]));` | Sort in place by each interval's ending coordinate. |
| [6](Solution.java#L6) | `int end=Integer.MIN_VALUE, removed=0;` | Start with an endpoint that cannot block the first interval and zero removals. |
| [7](Solution.java#L7) | `for(int[] interval:intervals) {` | Visit intervals in increasing end order. |
| [8](Solution.java#L8) | `if(interval[0]<end) removed++;` | A start strictly before the last kept end overlaps, so count a removal. |
| [9](Solution.java#L9) | `else end=interval[1];` | Otherwise keep this interval and update the last ending coordinate. |
| [11](Solution.java#L11) | `return removed;` | Return the removal count. |

Blank lines improve readability. A standalone closing brace ends the current block.

## Hinglish

### Question kya pooch raha hai?

Minimum intervals hatao taaki bache hue overlap na karein. Ek ka end aur doosre ka start same ho sakta hai.

### Ye approach kyun?

Jitne zyada intervals rakhoge utne kam hatane padenge. Compatible intervals mein sabse pehle khatam hone wala chuno taaki aage ke liye maximum room bache.

### Example step by step

[[1,3],[2,4],[3,5]] mein [1,3] rakho, [2,4] hatao, phir [3,5] rakho. Answer 1.

### Time aur space

Time O(n log n) aur Java object-array sort ki worst-case extra space O(n) hai.

### Code line by line

| Line | Java code | Is line ka kaam |
| --- | --- | --- |
| [1](Solution.java#L1) | `import java.util.*;` | Java utility classes available karo. Jahan utilities use nahi hoti, wahaan ye import optional hai. |
| [3](Solution.java#L3) | `class Solution {` | Solution class define karo jise LeetCode call karta hai. |
| [4](Solution.java#L4) | `public int eraseOverlapIntervals(int[][] intervals) {` | Start/end pairs ka array lo. |
| [5](Solution.java#L5) | `Arrays.sort(intervals,Comparator.comparingInt(interval -> interval[1]));` | Intervals ko end coordinate se in place sort karo. |
| [6](Solution.java#L6) | `int end=Integer.MIN_VALUE, removed=0;` | End ko itna chhota rakho ki first interval block na ho. Removals zero se start karo. |
| [7](Solution.java#L7) | `for(int[] interval:intervals) {` | Intervals ko increasing end order mein dekho. |
| [8](Solution.java#L8) | `if(interval[0]<end) removed++;` | Start agar last kept end se strictly chhota hai toh overlap hai, removal count badhao. |
| [9](Solution.java#L9) | `else end=interval[1];` | Warna interval rakho aur last end update karo. |
| [11](Solution.java#L11) | `return removed;` | Removal count return karo. |

Blank lines readability ke liye hain. Akeli closing brace current block band karti hai.

## Complete Java solution

```java
import java.util.*;

class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,Comparator.comparingInt(interval -> interval[1]));
        int end=Integer.MIN_VALUE, removed=0;
        for(int[] interval:intervals) {
            if(interval[0]<end) removed++;
            else end=interval[1];
        }
        return removed;
    }
}
```
