package AI_PRACT;
import java.util.*;

public class TicTacToeMinimax {

    // 'X' -> human, 'O' -> AI
    static char HUMAN = 'X';
    static char AI = 'O';
    static char EMPTY = '_';

    public static void main(String[] args) {
        // Example board: change it to test other situations
        char[][] board = {
            { 'X', 'O', 'X' },
            { 'O', 'X', '_' },
            { '_', '_', '_' }
        };

        System.out.println("Current board:");
        printBoard(board);

        int[] best = findBestMove(board);
        if (best[0] == -1) {
            System.out.println("No moves left or game over.");
        } else {
            System.out.println("AI chooses row " + best[0] + ", col " + best[1]);
            board[best[0]][best[1]] = AI;
            System.out.println("Board after AI move:");
            printBoard(board);
        }
    }

    // Find the best move for AI using minimax
    public static int[] findBestMove(char[][] board) {
        int bestVal = Integer.MIN_VALUE;
        int[] bestMove = { -1, -1 };

        if (!isMovesLeft(board) || evaluate(board) != 0) return bestMove;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == EMPTY) {
                    board[i][j] = AI;
                    int moveVal = minimax(board, 0, false);
                    board[i][j] = EMPTY;

                    if (moveVal > bestVal) {
                        bestVal = moveVal;
                        bestMove[0] = i;
                        bestMove[1] = j;
                    }
                }
            }
        }
        return bestMove;
    }

    // Minimax: returns score for current board
    // depth not strictly needed for tic-tac-toe scoring but kept to prefer faster wins
    public static int minimax(char[][] board, int depth, boolean isMax) {
        int score = evaluate(board);

        // If someone has won the game, return score adjusted by depth
        if (score == 10) return score - depth;   // AI win -> higher is better, prefer quick win
        if (score == -10) return score + depth;  // Human win -> lower is worse, prefer slow loss

        // If no moves left -> draw
        if (!isMovesLeft(board)) return 0;

        if (isMax) {
            int best = Integer.MIN_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == EMPTY) {
                        board[i][j] = AI;
                        best = Math.max(best, minimax(board, depth + 1, false));
                        board[i][j] = EMPTY;
                    }
                }
            }
            return best;
        } else {
            int best = Integer.MAX_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == EMPTY) {
                        board[i][j] = HUMAN;
                        best = Math.min(best, minimax(board, depth + 1, true));
                        board[i][j] = EMPTY;
                    }
                }
            }
            return best;
        }
    }

    // Evaluate board: +10 if AI wins, -10 if HUMAN wins, 0 otherwise
    public static int evaluate(char[][] b) {
        // Rows
        for (int row = 0; row < 3; row++) {
            if (b[row][0] == b[row][1] && b[row][1] == b[row][2]) {
                if (b[row][0] == AI) return 10;
                if (b[row][0] == HUMAN) return -10;
            }
        }
        // Columns
        for (int col = 0; col < 3; col++) {
            if (b[0][col] == b[1][col] && b[1][col] == b[2][col]) {
                if (b[0][col] == AI) return 10;
                if (b[0][col] == HUMAN) return -10;
            }
        }
        // Diagonals
        if (b[0][0] == b[1][1] && b[1][1] == b[2][2]) {
            if (b[0][0] == AI) return 10;
            if (b[0][0] == HUMAN) return -10;
        }
        if (b[0][2] == b[1][1] && b[1][1] == b[2][0]) {
            if (b[0][2] == AI) return 10;
            if (b[0][2] == HUMAN) return -10;
        }
        return 0;
    }

    // Check if moves remain
    public static boolean isMovesLeft(char[][] board) {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == EMPTY) return true;
        return false;
    }

    // Simple board printer
    public static void printBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) System.out.print(board[i][j] + " ");
            System.out.println();
        }
        System.out.println();
    }
}
