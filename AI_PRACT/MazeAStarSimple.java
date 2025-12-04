package AI_PRACT;
import java.util.*;

public class MazeAStarSimple {

    // 0 = free, 1 = obstacle
    static int[][] maze = {
        {0,0,0,1},
        {0,1,0,0},
        {0,0,0,1},
        {0,0,0,0}
    };

    static int n = maze.length;
    static int m = maze[0].length;

    static class Node {
        int r, c, g, h, f;
        Node(int r, int c, int g, int h) {
            this.r = r;
            this.c = c;
            this.g = g;
            this.h = h;
            this.f = g + h;
        }
    }

    public static void main(String[] args) {
        cfs();   // Simple A* Search
    }

    public static void cfs() {

        boolean[][] visited = new boolean[n][m];
        PriorityQueue<Node> pq = new PriorityQueue<>(
            (a,b) -> a.f - b.f  // smallest f = g + h first
        );

        int startH = Math.abs(0 - (n-1)) + Math.abs(0 - (m-1));
        pq.add(new Node(0, 0, 0, startH));

        int[][] dirs = {
            {-1,0},{1,0},{0,-1},{0,1}
        };

        System.out.println("Visiting order:");

        while (!pq.isEmpty()) {
            Node cur = pq.poll();

            if (cur.r < 0 || cur.r >= n || cur.c < 0 || cur.c >= m) continue;
            if (maze[cur.r][cur.c] == 1) continue;
            if (visited[cur.r][cur.c]) continue;

            visited[cur.r][cur.c] = true;
            System.out.println("(" + cur.r + "," + cur.c + ")");

            // GOAL
            if (cur.r == n-1 && cur.c == m-1) {
                System.out.println("\nGoal Reached!");
                return;
            }

            // Expand neighbors
            for (int[] d : dirs) {
                int nr = cur.r + d[0];
                int nc = cur.c + d[1];

                if (nr >= 0 && nr < n && nc >= 0 && nc < m && maze[nr][nc] == 0) {
                    int ng = cur.g + 1; // cost so far
                    int nh = Math.abs(nr - (n-1)) + Math.abs(nc - (m-1)); // heuristic
                    pq.add(new Node(nr, nc, ng, nh));
                }
            }
        }

        System.out.println("No path found!");
    }
}
