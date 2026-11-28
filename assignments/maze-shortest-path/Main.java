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
