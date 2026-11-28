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
