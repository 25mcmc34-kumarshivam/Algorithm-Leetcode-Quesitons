# Maze Shortest Path

[Java source](Main.java)

Run this program from its own folder with Java 17 or later.

```sh
javac Main.java
java Main
```

## English

### What the problem asks

The assignment refers to a maze discussed in class without giving its rules. This implementation solves a rectangular grid maze with one start and one exit. It returns the fewest moves, or -1 when there is no route.

### Input and output

Read R C, then R strings of C characters. S is the start, E is the exit, . is open, and # is a wall. A move goes one cell up, down, left, or right. Print one integer.

### Why this approach works

Breadth-first search uses a queue to visit cells in order of distance from S. Each move has the same cost, so the first exit distance is the smallest. Mark cells as soon as they enter the queue to prevent repeat visits.

### Worked example

In the sample below, start at (0,0), go right twice to (0,2), then down twice to (2,2). The 0-based coordinates differ by two rows and two columns, so four moves is optimal.

**Sample input**

```text
3 3
S..
##.
..E
```

**Sample output**

```text
4
```

### Time and space

Each cell is inspected at most once by BFS, with four neighbor checks per visit. Time and space are both O(R × C).

### Line-by-line walkthrough

| Line | Java code | What it does |
| --- | --- | --- |
| [1](Main.java#L1) | `import java.io.*;` | Read the grid through buffered input. |
| [2](Main.java#L2) | `import java.util.*;` | Use a queue, arrays utilities, and a line tokenizer. |
| [4](Main.java#L4) | `public class Main {` | Define the command-line application. |
| [5](Main.java#L5) | `static int shortestPath(char[][] maze) {` | Compute the number of moves through this grid. |
| [6](Main.java#L6) | `int rows = maze.length;` | Read the row count. |
| [7](Main.java#L7) | `int cols = maze[0].length;` | Read the column count. |
| [8](Main.java#L8) | `int[][] distance = new int[rows][cols];` | Keep one distance per cell. |
| [9](Main.java#L9) | `Queue<Integer> queue = new ArrayDeque<>();` | Use a first-in, first-out queue to explore nearer cells first. |
| [11](Main.java#L11) | `for (int row = 0; row < rows; row++) {` | Scan each row to initialize distances and locate the start. |
| [12](Main.java#L12) | `Arrays.fill(distance[row], -1);` | Use -1 as the marker for a cell that has never been queued. |
| [13](Main.java#L13) | `for (int col = 0; col < cols; col++) {` | Inspect each column in this row. |
| [14](Main.java#L14) | `if (maze[row][col] == 'S') {` | Start the search at the cell labeled S. |
| [15](Main.java#L15) | `distance[row][col] = 0;` | Start is zero moves from itself. |
| [16](Main.java#L16) | `queue.add(row * cols + col);` | Encode a row and column into one integer for the queue. |
| [21](Main.java#L21) | `int[] rowStep = {-1, 1, 0, 0};` | Row changes for up, down, left, and right. |
| [22](Main.java#L22) | `int[] colStep = {0, 0, -1, 1};` | Pair each row change with its matching column change. |
| [23](Main.java#L23) | `while (!queue.isEmpty()) {` | Explore until the queue runs out or the exit is found. |
| [24](Main.java#L24) | `int cell = queue.remove();` | Take the oldest waiting cell. |
| [25](Main.java#L25) | `int row = cell / cols;` | Integer division recovers the row. |
| [26](Main.java#L26) | `int col = cell % cols;` | The remainder recovers the column. |
| [27](Main.java#L27) | `if (maze[row][col] == 'E') return distance[row][col];` | The exit was reached in the fewest moves because BFS processed all earlier distances first. |
| [28](Main.java#L28) | `for (int direction = 0; direction < rowStep.length; direction++) {` | Try all four movement directions. |
| [29](Main.java#L29) | `int nextRow = row + rowStep[direction];` | Calculate the candidate row. |
| [30](Main.java#L30) | `int nextCol = col + colStep[direction];` | Calculate the candidate column. |
| [31](Main.java#L31) | `if (nextRow < 0 \|\| nextRow >= rows \|\| nextCol < 0 \|\| nextCol >= cols) continue;` | Skip outside coordinates before accessing either array. |
| [32](Main.java#L32) | `if (maze[nextRow][nextCol] == '#' \|\| distance[nextRow][nextCol] != -1) continue;` | Skip walls and cells already discovered. |
| [33](Main.java#L33) | `distance[nextRow][nextCol] = distance[row][col] + 1;` | Mark the neighbor at exactly one more move than this cell. |
| [34](Main.java#L34) | `queue.add(nextRow * cols + nextCol);` | Queue the neighbor for later exploration. |
| [37](Main.java#L37) | `return -1;` | Return -1 after exhausting all reachable cells without an exit. |
| [40](Main.java#L40) | `public static void main(String[] args) throws IOException {` | Read a maze from standard input and print its answer. |
| [41](Main.java#L41) | `BufferedReader input = new BufferedReader(new InputStreamReader(System.in));` | Read input by lines. |
| [42](Main.java#L42) | `StringTokenizer header = new StringTokenizer(input.readLine());` | Separate the row and column counts. |
| [43](Main.java#L43) | `int rows = Integer.parseInt(header.nextToken());` | Read the number of grid rows. |
| [44](Main.java#L44) | `int cols = Integer.parseInt(header.nextToken());` | Read the expected width. |
| [45](Main.java#L45) | `char[][] maze = new char[rows][];` | Make room for all input rows. |
| [46](Main.java#L46) | `for (int row = 0; row < rows; row++) {` | Read the specified number of rows. |
| [47](Main.java#L47) | `maze[row] = input.readLine().toCharArray();` | Convert a text row into cells. |
| [48](Main.java#L48) | `if (maze[row].length != cols) throw new IllegalArgumentException("Wrong maze row width");` | Reject a malformed row before searching. |
| [50](Main.java#L50) | `System.out.println(shortestPath(maze));` | Print the minimum moves or -1. |

A standalone closing brace ends the current block.

## Hinglish

### Question kya pooch raha hai?

Assignment class mein discuss hue maze ko refer karta hai aur rules nahi deta. Yahan rectangular grid mein ek start aur ek exit hai. Minimum moves return karo, aur route na mile toh -1.

### Input aur output

R C padho, phir C characters wali R strings. S start hai, E exit, . open cell aur # wall. Ek move mein up, down, left ya right jao. Ek integer print karo.

### Ye approach kyun?

Breadth-first search queue se cells ko S se distance ke order mein visit karti hai. Har move ka cost same hai, toh exit ki pehli distance minimum hai. Cell queue mein daalte hi mark karo taaki repeat visit na ho.

### Example step by step

Neeche ke sample mein (0,0) se do baar right jao aur (0,2) pahuncho. Phir do baar down jao aur (2,2) pahuncho. Zero-based coordinates mein do rows aur do columns ka difference hai, isliye minimum four moves hain.

**Sample input**

```text
3 3
S..
##.
..E
```

**Sample output**

```text
4
```

### Time aur space

BFS har cell ko maximum ek baar process karti hai aur chaar neighbors check karti hai. Time aur space dono O(R × C) hain.

### Code line by line

| Line | Java code | Is line ka kaam |
| --- | --- | --- |
| [1](Main.java#L1) | `import java.io.*;` | Buffered input se grid padho. |
| [2](Main.java#L2) | `import java.util.*;` | Queue, array utilities aur line tokenizer use karo. |
| [4](Main.java#L4) | `public class Main {` | Command-line application define karo. |
| [5](Main.java#L5) | `static int shortestPath(char[][] maze) {` | Is grid se exit tak moves gino. |
| [6](Main.java#L6) | `int rows = maze.length;` | Rows ki count lo. |
| [7](Main.java#L7) | `int cols = maze[0].length;` | Columns ki count lo. |
| [8](Main.java#L8) | `int[][] distance = new int[rows][cols];` | Har cell ke liye ek distance rakho. |
| [9](Main.java#L9) | `Queue<Integer> queue = new ArrayDeque<>();` | First-in, first-out queue use karo taaki paas ke cells pehle explore hon. |
| [11](Main.java#L11) | `for (int row = 0; row < rows; row++) {` | Distances initialize karne aur start dhoondhne ke liye har row scan karo. |
| [12](Main.java#L12) | `Arrays.fill(distance[row], -1);` | Jo cell queue mein nahi gaya uski distance -1 rakho. |
| [13](Main.java#L13) | `for (int col = 0; col < cols; col++) {` | Is row ka har column dekho. |
| [14](Main.java#L14) | `if (maze[row][col] == 'S') {` | S wale cell se search start karo. |
| [15](Main.java#L15) | `distance[row][col] = 0;` | Start se start tak zero moves hain. |
| [16](Main.java#L16) | `queue.add(row * cols + col);` | Row aur column ko queue ke liye ek integer mein encode karo. |
| [21](Main.java#L21) | `int[] rowStep = {-1, 1, 0, 0};` | Up, down, left aur right ke row changes rakho. |
| [22](Main.java#L22) | `int[] colStep = {0, 0, -1, 1};` | Har row change ko matching column change ke saath pair karo. |
| [23](Main.java#L23) | `while (!queue.isEmpty()) {` | Queue khatam hone ya exit milne tak explore karo. |
| [24](Main.java#L24) | `int cell = queue.remove();` | Sabse pehle queue mein aaya waiting cell nikalo. |
| [25](Main.java#L25) | `int row = cell / cols;` | Integer division se row nikalta hai. |
| [26](Main.java#L26) | `int col = cell % cols;` | Remainder se column nikalta hai. |
| [27](Main.java#L27) | `if (maze[row][col] == 'E') return distance[row][col];` | Exit minimum moves mein mila kyunki BFS ne chhoti distances pehle process ki. |
| [28](Main.java#L28) | `for (int direction = 0; direction < rowStep.length; direction++) {` | Chaaro movement directions try karo. |
| [29](Main.java#L29) | `int nextRow = row + rowStep[direction];` | Candidate row calculate karo. |
| [30](Main.java#L30) | `int nextCol = col + colStep[direction];` | Candidate column calculate karo. |
| [31](Main.java#L31) | `if (nextRow < 0 \|\| nextRow >= rows \|\| nextCol < 0 \|\| nextCol >= cols) continue;` | Kisi array ko access karne se pehle grid ke bahar wale coordinates skip karo. |
| [32](Main.java#L32) | `if (maze[nextRow][nextCol] == '#' \|\| distance[nextRow][nextCol] != -1) continue;` | Walls aur pehle se discovered cells skip karo. |
| [33](Main.java#L33) | `distance[nextRow][nextCol] = distance[row][col] + 1;` | Neighbor ko current cell se ek move zyada distance par mark karo. |
| [34](Main.java#L34) | `queue.add(nextRow * cols + nextCol);` | Neighbor ko baad mein explore karne ke liye queue mein daalo. |
| [37](Main.java#L37) | `return -1;` | Saare reachable cells dekhne ke baad exit nahi mila toh -1 return karo. |
| [40](Main.java#L40) | `public static void main(String[] args) throws IOException {` | Standard input se maze padho aur answer print karo. |
| [41](Main.java#L41) | `BufferedReader input = new BufferedReader(new InputStreamReader(System.in));` | Input line by line padho. |
| [42](Main.java#L42) | `StringTokenizer header = new StringTokenizer(input.readLine());` | Row aur column counts alag karo. |
| [43](Main.java#L43) | `int rows = Integer.parseInt(header.nextToken());` | Grid ki rows gino. |
| [44](Main.java#L44) | `int cols = Integer.parseInt(header.nextToken());` | Expected width padho. |
| [45](Main.java#L45) | `char[][] maze = new char[rows][];` | Saari input rows ke liye jagah banao. |
| [46](Main.java#L46) | `for (int row = 0; row < rows; row++) {` | Di gayi count ke hisaab se rows padho. |
| [47](Main.java#L47) | `maze[row] = input.readLine().toCharArray();` | Text row ko cells mein convert karo. |
| [48](Main.java#L48) | `if (maze[row].length != cols) throw new IllegalArgumentException("Wrong maze row width");` | Search se pehle galat width wali row reject karo. |
| [50](Main.java#L50) | `System.out.println(shortestPath(maze));` | Minimum moves ya -1 print karo. |

Akeli closing brace current block band karti hai.

## Complete Java solution

```java
import java.io.*;
import java.util.*;

public class Main {
    static int shortestPath(char[][] maze) {
        int rows = maze.length;
        int cols = maze[0].length;
        int[][] distance = new int[rows][cols];
        Queue<Integer> queue = new ArrayDeque<>();

        for (int row = 0; row < rows; row++) {
            Arrays.fill(distance[row], -1);
            for (int col = 0; col < cols; col++) {
                if (maze[row][col] == 'S') {
                    distance[row][col] = 0;
                    queue.add(row * cols + col);
                }
            }
        }

        int[] rowStep = {-1, 1, 0, 0};
        int[] colStep = {0, 0, -1, 1};
        while (!queue.isEmpty()) {
            int cell = queue.remove();
            int row = cell / cols;
            int col = cell % cols;
            if (maze[row][col] == 'E') return distance[row][col];
            for (int direction = 0; direction < rowStep.length; direction++) {
                int nextRow = row + rowStep[direction];
                int nextCol = col + colStep[direction];
                if (nextRow < 0 || nextRow >= rows || nextCol < 0 || nextCol >= cols) continue;
                if (maze[nextRow][nextCol] == '#' || distance[nextRow][nextCol] != -1) continue;
                distance[nextRow][nextCol] = distance[row][col] + 1;
                queue.add(nextRow * cols + nextCol);
            }
        }
        return -1;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer header = new StringTokenizer(input.readLine());
        int rows = Integer.parseInt(header.nextToken());
        int cols = Integer.parseInt(header.nextToken());
        char[][] maze = new char[rows][];
        for (int row = 0; row < rows; row++) {
            maze[row] = input.readLine().toCharArray();
            if (maze[row].length != cols) throw new IllegalArgumentException("Wrong maze row width");
        }
        System.out.println(shortestPath(maze));
    }
}
```
