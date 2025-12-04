package AI_PRACT;
import java.util.*;

public class EightPuzzleHillClimb {

    // Start state (change if needed)
    static int[][] start = {
        {2, 8, 3},
        {1, 6, 4},
        {7, 0, 5}
    };

    // Goal state (change if needed)
    static int[][] goal = {
        {1, 2, 3},
        {8, 0, 4},
        {7, 6, 5}
    };

    public static void main(String[] args) {
        System.out.println("Steepest-Ascent Hill Climbing (Misplaced Tiles Heuristic)");
        System.out.println("Start:");
        print(start);
        cfs(start);        // Only single function used for search
    }

    public static void cfs(int[][] s) {

        int currentH = misplaced(s);
        System.out.println("Heuristic = " + currentH);

        if (currentH == 0) {
            System.out.println("Already at goal!");
            return;
        }

        int steps = 0;

        while (true) {
            steps++;

            // 1. Find the blank position
            int bi = 0, bj = 0;
            for (int i = 0; i < 3; i++)
                for (int j = 0; j < 3; j++)
                    if (s[i][j] == 0) { bi = i; bj = j; }

            // 2. Generate possible moves
            int[][] dirs = { {-1,0}, {1,0}, {0,-1}, {0,1} };

            int bestH = Integer.MAX_VALUE;
            int[][] bestState = null;

            for (int[] d : dirs) {
                int ni = bi + d[0], nj = bj + d[1];

                if (ni >= 0 && ni < 3 && nj >= 0 && nj < 3) {

                    // Copy current state to new state
                    int[][] ns = new int[3][3];
                    for (int i = 0; i < 3; i++)
                        System.arraycopy(s[i], 0, ns[i], 0, 3);

                    // Swap blank with neighbor
                    ns[bi][bj] = ns[ni][nj];
                    ns[ni][nj] = 0;

                    int h = misplaced(ns);

                    if (h < bestH) {
                        bestH = h;
                        bestState = ns;
                    }
                }
            }

            System.out.println("\nStep " + steps + " - Best neighbor heuristic = " + bestH);

            if (bestH >= currentH) {
                System.out.println("No better neighbor found. Stuck in local optimum!");
                System.out.println("Final State (heuristic " + currentH + "):");
                print(s);
                return;
            }

            // Move to the best neighbor
            s = bestState;
            currentH = bestH;

            System.out.println("Moved to:");
            print(s);

            if (currentH == 0) {
                System.out.println("🎉 Goal reached in " + steps + " steps!");
                return;
            }
        }
    }

    // ----------------- Helper Functions (Simple & compact) -----------------

    // Misplaced Tiles Heuristic
    static int misplaced(int[][] a) {
        int count = 0;
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (a[i][j] != 0 && a[i][j] != goal[i][j])
                    count++;
        return count;
    }

    // Print 3×3 matrix
    static void print(int[][] a) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++)
                System.out.print(a[i][j] + " ");
            System.out.println();
        }
    }
}
