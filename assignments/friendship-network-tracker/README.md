# Friendship Network Tracker

[Java source](Main.java)

Run this program from its own folder with Java 17 or later.

```sh
javac Main.java
java Main
```

## English

### What the problem asks

Process friendship updates and queries for users numbered 1 through N. Two users are connected if a chain of friendships joins them. Circle size includes the queried user.

### Input and output

Read N Q, followed by Q commands. AddFriend X Y merges circles and prints nothing. AreConnected X Y prints YES or NO. CircleSize X prints an integer.

### Why this approach works

Use union-find. Each circle has a root that keeps its size. Linking the smaller circle to the larger one keeps parent chains short, and finding a root shortens the chain further.

### Worked example

After AddFriend 1 2 and AddFriend 2 3, both 1 and 3 lead to the same root, so AreConnected 1 3 prints YES. CircleSize 2 prints 3. Adding friendship 4 5 creates a separate circle of size 2.

**Sample input**

```text
6 7
AddFriend 1 2
AddFriend 2 3
AreConnected 1 3
CircleSize 2
AddFriend 4 5
AreConnected 1 5
CircleSize 4
```

**Sample output**

```text
YES
3
NO
2
```

### Time and space

Setup takes O(N). Each operation takes amortized O(α(N)), which is close to constant in practice. The arrays take O(N) space. Output is buffered and written as queries are processed.

### Line-by-line walkthrough

| Line | Java code | What it does |
| --- | --- | --- |
| [1](Main.java#L1) | `import java.io.*;` | Use buffered input and output for the command-line program. |
| [2](Main.java#L2) | `import java.util.StringTokenizer;` | Split a line into tokens such as a command and user IDs. |
| [4](Main.java#L4) | `public class Main {` | Define the program's entry class. |
| [5](Main.java#L5) | `private static class Circles {` | Keep the union-find data and operations together. |
| [6](Main.java#L6) | `private final int[] parent;` | Store a link toward each user's representative. |
| [7](Main.java#L7) | `private final int[] size;` | Store the member count at each root. |
| [9](Main.java#L9) | `Circles(int users) {` | Create one starting circle for each user. |
| [10](Main.java#L10) | `parent = new int[users + 1];` | Reserve slot zero so user IDs map directly to indexes. |
| [11](Main.java#L11) | `size = new int[users + 1];` | Allocate a size slot for every user ID. |
| [12](Main.java#L12) | `for (int user = 1; user <= users; user++) {` | Visit every valid user ID. |
| [13](Main.java#L13) | `parent[user] = user;` | A singleton user is their own representative. |
| [14](Main.java#L14) | `size[user] = 1;` | A singleton circle contains one member. |
| [18](Main.java#L18) | `int find(int user) {` | Find the root of the user's current circle. |
| [19](Main.java#L19) | `while (user != parent[user]) {` | Follow links until a user points to itself. |
| [20](Main.java#L20) | `parent[user] = parent[parent[user]];` | Link directly to the grandparent to shorten later searches. |
| [21](Main.java#L21) | `user = parent[user];` | Continue from the new parent. |
| [23](Main.java#L23) | `return user;` | Return the representative. |
| [26](Main.java#L26) | `void addFriend(int first, int second) {` | Join the circles of the two users. |
| [27](Main.java#L27) | `int a = find(first);` | Find the first circle's root. |
| [28](Main.java#L28) | `int b = find(second);` | Find the second circle's root. |
| [29](Main.java#L29) | `if (a == b) return;` | Skip a repeated or redundant friendship without double-counting members. |
| [30](Main.java#L30) | `if (size[a] < size[b]) {` | Swap the root variables when the first circle is smaller. |
| [31](Main.java#L31) | `int temporary = a;` | Save the old first root. |
| [32](Main.java#L32) | `a = b;` | Put the larger circle's root in a. |
| [33](Main.java#L33) | `b = temporary;` | Put the smaller circle's root in b. |
| [35](Main.java#L35) | `parent[b] = a;` | Attach the smaller circle under the larger root. |
| [36](Main.java#L36) | `size[a] += size[b];` | Update the surviving root's total member count. |
| [39](Main.java#L39) | `int circleSize(int user) {` | Look up the size of the entire circle. |
| [40](Main.java#L40) | `return size[find(user)];` | Read the count from the current root because other slots can be stale. |
| [44](Main.java#L44) | `public static void main(String[] args) throws IOException {` | Read the specified input and print query answers. |
| [45](Main.java#L45) | `BufferedReader input = new BufferedReader(new InputStreamReader(System.in));` | Read standard input one line at a time. |
| [46](Main.java#L46) | `PrintWriter output = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));` | Buffer answers before writing them to standard output. |
| [47](Main.java#L47) | `StringTokenizer header = new StringTokenizer(input.readLine());` | Split the first line into N and Q. |
| [48](Main.java#L48) | `Circles circles = new Circles(Integer.parseInt(header.nextToken()));` | Initialize all N users. |
| [49](Main.java#L49) | `int queries = Integer.parseInt(header.nextToken());` | Read how many commands follow. |
| [51](Main.java#L51) | `for (int i = 0; i < queries; i++) {` | Process exactly Q commands. |
| [52](Main.java#L52) | `StringTokenizer command = new StringTokenizer(input.readLine());` | Split the next command line. |
| [53](Main.java#L53) | `String operation = command.nextToken();` | Read the operation name. |
| [54](Main.java#L54) | `int user = Integer.parseInt(command.nextToken());` | Every operation includes a first user ID. |
| [55](Main.java#L55) | `switch (operation) {` | Select the action requested by the command. |
| [56](Main.java#L56) | `case "AddFriend" -> circles.addFriend(user, Integer.parseInt(command.nextToken()));` | Read the second ID and join the circles without printing. |
| [57](Main.java#L57) | `case "AreConnected" -> output.println(` | Print the result of comparing roots. |
| [58](Main.java#L58) | `circles.find(user) == circles.find(Integer.parseInt(command.nextToken())) ? "YES" : "NO");` | Equal roots mean the users are connected. |
| [59](Main.java#L59) | `case "CircleSize" -> output.println(circles.circleSize(user));` | Print the number of members including the user. |
| [60](Main.java#L60) | `default -> throw new IllegalArgumentException("Unknown command: " + operation);` | Report an operation outside the allowed command set. |
| [63](Main.java#L63) | `output.flush();` | Send the remaining buffered answers to standard output. |

A standalone closing brace ends the current block.

## Hinglish

### Question kya pooch raha hai?

Users 1 se N tak numbered hain. Friendship updates aur queries process karo. Agar friendship chain se do users judte hain toh woh connected hain. Circle size mein queried user bhi count hota hai.

### Input aur output

N Q padho, phir Q commands. AddFriend X Y circles merge karta hai aur kuch print nahi karta. AreConnected X Y par YES ya NO print karo. CircleSize X par size print karo.

### Ye approach kyun?

Union-find use karo. Har circle ka ek root size store karta hai. Chhote circle ko bade circle se jodne par parent chains chhoti rehti hain. Root dhoondhte waqt chain aur chhoti hoti hai.

### Example step by step

AddFriend 1 2 aur AddFriend 2 3 ke baad 1 aur 3 ka root same hai, toh AreConnected 1 3 ka output YES hai. CircleSize 2 ka answer 3 hai. Friendship 4 5 add karne se size 2 ka alag circle banta hai.

**Sample input**

```text
6 7
AddFriend 1 2
AddFriend 2 3
AreConnected 1 3
CircleSize 2
AddFriend 4 5
AreConnected 1 5
CircleSize 4
```

**Sample output**

```text
YES
3
NO
2
```

### Time aur space

Setup O(N) hai. Har operation amortized O(α(N)) leta hai, jo practically constant ke kareeb hai. Arrays O(N) space leti hain. Queries process hote waqt output buffer mein likhte hain.

### Code line by line

| Line | Java code | Is line ka kaam |
| --- | --- | --- |
| [1](Main.java#L1) | `import java.io.*;` | Command-line program ke liye buffered input aur output use karo. |
| [2](Main.java#L2) | `import java.util.StringTokenizer;` | Line ko command aur user IDs jaise tokens mein todo. |
| [4](Main.java#L4) | `public class Main {` | Program ki entry class define karo. |
| [5](Main.java#L5) | `private static class Circles {` | Union-find ka data aur operations saath rakho. |
| [6](Main.java#L6) | `private final int[] parent;` | Har user ke representative ki taraf parent link store karo. |
| [7](Main.java#L7) | `private final int[] size;` | Har root par members ki count store karo. |
| [9](Main.java#L9) | `Circles(int users) {` | Har user ke liye shuru mein ek circle banao. |
| [10](Main.java#L10) | `parent = new int[users + 1];` | Slot zero spare rakho taaki user ID direct index ban sake. |
| [11](Main.java#L11) | `size = new int[users + 1];` | Har user ID ke liye size ka slot banao. |
| [12](Main.java#L12) | `for (int user = 1; user <= users; user++) {` | Har valid user ID par loop chalao. |
| [13](Main.java#L13) | `parent[user] = user;` | Akela user khud apna representative hai. |
| [14](Main.java#L14) | `size[user] = 1;` | Akele user ke circle mein ek member hai. |
| [18](Main.java#L18) | `int find(int user) {` | User ke current circle ka root dhoondo. |
| [19](Main.java#L19) | `while (user != parent[user]) {` | Links follow karo jab tak user khud ko point kare. |
| [20](Main.java#L20) | `parent[user] = parent[parent[user]];` | Grandparent se direct link karo taaki aage search chhoti ho. |
| [21](Main.java#L21) | `user = parent[user];` | Naye parent se search continue karo. |
| [23](Main.java#L23) | `return user;` | Representative return karo. |
| [26](Main.java#L26) | `void addFriend(int first, int second) {` | Dono users ke circles jodo. |
| [27](Main.java#L27) | `int a = find(first);` | First circle ka root dhoondo. |
| [28](Main.java#L28) | `int b = find(second);` | Second circle ka root dhoondo. |
| [29](Main.java#L29) | `if (a == b) return;` | Same circle mein hain toh return karo taaki members double count na hon. |
| [30](Main.java#L30) | `if (size[a] < size[b]) {` | First circle chhota hai toh root variables swap karo. |
| [31](Main.java#L31) | `int temporary = a;` | Purana first root save karo. |
| [32](Main.java#L32) | `a = b;` | Bade circle ka root a mein rakho. |
| [33](Main.java#L33) | `b = temporary;` | Chhote circle ka root b mein rakho. |
| [35](Main.java#L35) | `parent[b] = a;` | Chhote circle ko bade root ke neeche jodo. |
| [36](Main.java#L36) | `size[a] += size[b];` | Jo root bacha uski total member count update karo. |
| [39](Main.java#L39) | `int circleSize(int user) {` | Poore circle ka size dekho. |
| [40](Main.java#L40) | `return size[find(user)];` | Current root se count padho kyunki baaki slots mein purani value ho sakti hai. |
| [44](Main.java#L44) | `public static void main(String[] args) throws IOException {` | Diya hua input padho aur query answers print karo. |
| [45](Main.java#L45) | `BufferedReader input = new BufferedReader(new InputStreamReader(System.in));` | Standard input se ek baar mein ek line padho. |
| [46](Main.java#L46) | `PrintWriter output = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));` | Answers ko buffer karke standard output par likho. |
| [47](Main.java#L47) | `StringTokenizer header = new StringTokenizer(input.readLine());` | First line ko N aur Q mein todo. |
| [48](Main.java#L48) | `Circles circles = new Circles(Integer.parseInt(header.nextToken()));` | Saare N users initialize karo. |
| [49](Main.java#L49) | `int queries = Integer.parseInt(header.nextToken());` | Padho kitni commands aage hain. |
| [51](Main.java#L51) | `for (int i = 0; i < queries; i++) {` | Exactly Q commands process karo. |
| [52](Main.java#L52) | `StringTokenizer command = new StringTokenizer(input.readLine());` | Agli command line ko tokens mein todo. |
| [53](Main.java#L53) | `String operation = command.nextToken();` | Operation ka naam padho. |
| [54](Main.java#L54) | `int user = Integer.parseInt(command.nextToken());` | Har operation mein pehla user ID padho. |
| [55](Main.java#L55) | `switch (operation) {` | Command ke hisaab se action chuno. |
| [56](Main.java#L56) | `case "AddFriend" -> circles.addFriend(user, Integer.parseInt(command.nextToken()));` | Second ID padho aur circles jodo. Koi output nahi. |
| [57](Main.java#L57) | `case "AreConnected" -> output.println(` | Roots compare karke result print karo. |
| [58](Main.java#L58) | `circles.find(user) == circles.find(Integer.parseInt(command.nextToken())) ? "YES" : "NO");` | Roots equal hain toh users connected hain. |
| [59](Main.java#L59) | `case "CircleSize" -> output.println(circles.circleSize(user));` | User ko mila kar total member count print karo. |
| [60](Main.java#L60) | `default -> throw new IllegalArgumentException("Unknown command: " + operation);` | Allowed commands ke bahar operation aaye toh error do. |
| [63](Main.java#L63) | `output.flush();` | Buffer mein bache answers standard output par bhejo. |

Akeli closing brace current block band karti hai.

## Complete Java solution

```java
import java.io.*;
import java.util.StringTokenizer;

public class Main {
    private static class Circles {
        private final int[] parent;
        private final int[] size;

        Circles(int users) {
            parent = new int[users + 1];
            size = new int[users + 1];
            for (int user = 1; user <= users; user++) {
                parent[user] = user;
                size[user] = 1;
            }
        }

        int find(int user) {
            while (user != parent[user]) {
                parent[user] = parent[parent[user]];
                user = parent[user];
            }
            return user;
        }

        void addFriend(int first, int second) {
            int a = find(first);
            int b = find(second);
            if (a == b) return;
            if (size[a] < size[b]) {
                int temporary = a;
                a = b;
                b = temporary;
            }
            parent[b] = a;
            size[a] += size[b];
        }

        int circleSize(int user) {
            return size[find(user)];
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter output = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        StringTokenizer header = new StringTokenizer(input.readLine());
        Circles circles = new Circles(Integer.parseInt(header.nextToken()));
        int queries = Integer.parseInt(header.nextToken());

        for (int i = 0; i < queries; i++) {
            StringTokenizer command = new StringTokenizer(input.readLine());
            String operation = command.nextToken();
            int user = Integer.parseInt(command.nextToken());
            switch (operation) {
                case "AddFriend" -> circles.addFriend(user, Integer.parseInt(command.nextToken()));
                case "AreConnected" -> output.println(
                        circles.find(user) == circles.find(Integer.parseInt(command.nextToken())) ? "YES" : "NO");
                case "CircleSize" -> output.println(circles.circleSize(user));
                default -> throw new IllegalArgumentException("Unknown command: " + operation);
            }
        }
        output.flush();
    }
}
```
