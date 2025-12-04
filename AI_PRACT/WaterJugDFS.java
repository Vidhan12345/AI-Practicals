package AI_PRACT;
import java.util.*;

public class WaterJugDFS {

    static int capA = 4;      // Capacity of Jug A
    static int capB = 3;      // Capacity of Jug B

    static int goalA = 0;     // Goal for Jug A
    static int goalB = 2;     // Goal for Jug B

    static Set<String> visited = new HashSet<>();

    public static void main(String[] args) {
        System.out.println("DFS for Water Jug Problem:");
        dfs(0, 0);  // start state (0,0)
    }

    public static void dfs(int a, int b) {

        String state = a + "," + b;

        if (visited.contains(state)) return;
        visited.add(state);

        System.out.println("Visited: (" + a + ", " + b + ")");

        // Goal condition: (0,2)
        if (a == goalA && b == goalB) {
            System.out.println("\nGoal Reached at: (" + a + ", " + b + ")");
            System.exit(0);
        }

        // DFS exploring all possible operations:

        // 1. Fill Jug A
        dfs(capA, b);

        // 2. Fill Jug B
        dfs(a, capB);

        // 3. Empty Jug A
        dfs(0, b);

        // 4. Empty Jug B
        dfs(a, 0);

        // 5. Pour A → B
        int pourAB = Math.min(a, capB - b);
        dfs(a - pourAB, b + pourAB);

        // 6. Pour B → A
        int pourBA = Math.min(b, capA - a);
        dfs(a + pourBA, b - pourBA);
    }
}
