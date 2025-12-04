package AI_PRACT;
import java.util.*;

public class MissionariesCannibals {

    static int totalM = 3;           // total missionaries
    static int totalC = 3;           // total cannibals
    static Set<String> visited = new HashSet<>();

    public static void main(String[] args) {
        System.out.println("DFS for Missionaries and Cannibals:");
        cfs(totalM, totalC, 0); // start: all on left, boat on left (0)
    }

    // m = missionaries on left, c = cannibals on left, boat: 0=left, 1=right
    public static void cfs(int m, int c, int boat) {

        String state = m + "," + c + "," + boat;
        if (visited.contains(state)) return;
        visited.add(state);

        System.out.println("Visited: (" + m + ", " + c + ", boat=" + boat + ")");

        // goal: no one left on left side
        if (m == 0 && c == 0) {
            System.out.println("\nGoal reached: (0, 0, boat=1)");
            System.exit(0);
        }

        // possible moves the boat can carry: (dm, dc)
        int[][] moves = { {2,0}, {1,0}, {0,2}, {0,1}, {1,1} };

        for (int[] mv : moves) {
            int dm = mv[0], dc = mv[1];
            int nm = m, nc = c, nboat = 1 - boat;

            // if boat on left, move from left -> right (subtract)
            if (boat == 0) {
                nm = m - dm;
                nc = c - dc;
            } else { // boat on right, move right -> left (add)
                nm = m + dm;
                nc = c + dc;
            }

            // check bounds
            if (nm < 0 || nc < 0 || nm > totalM || nc > totalC) continue;

            // safety check on left bank: missionaries >= cannibals or missionaries == 0
            if (nm > 0 && nm < nc) continue;

            // safety check on right bank:
            int rm = totalM - nm; // missionaries on right
            int rc = totalC - nc; // cannibals on right
            if (rm > 0 && rm < rc) continue;

            // valid next state -> recurse
            cfs(nm, nc, nboat);
        }
    }
}
