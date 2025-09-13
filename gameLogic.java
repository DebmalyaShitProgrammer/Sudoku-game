import java.util.*;

class gameLogic {
    static int[][][][] board = new int[3][3][3][3];
    static int[][][][] solvedBoard = new int[3][3][3][3];

    static boolean isValidSudoku()
    {
        // checks all (3x3) subgrids
        for (int parentRow = 0; parentRow < 3; parentRow++)
        {
            for (int parentCol = 0; parentCol < 3; parentCol++)
            {
                if (!isValidSubgrid(board[parentRow][parentCol]))
                {
                    return false;
                }
            }
        }

        // checks all (9x1) global rows
        for (int globalRow = 0; globalRow < 9; globalRow++)
        {
            if (!isValidRow(globalRow))
            {
                return false;
            }
        }

        // checks all (1x9) global columns
        for (int globalCol = 0; globalCol < 9; globalCol++)
        {
            if (!isValidColumn(globalCol))
            {
                return false;
            }
        }

        return true;
    }

    // checks subgrid for uniqueness and sum
    private static boolean isValidSubgrid(int[][] subgrid)
    {
        boolean[] seen = new boolean[10];
        int sum = 0;
        for (int[] row : subgrid)
        {
            for (int num : row)
            {
                if (num < 1 || num > 9 || seen[num])
                {
                    return false;
                }
                seen[num] = true;
                sum += num;
            }
        }
        return sum == 45;
    }

    // checks global row
    private static boolean isValidRow(int globalRow)
    {
        boolean[] seen = new boolean[10];
        int parentRow = globalRow / 3;
        int subRow = globalRow % 3;
        for (int parentCol = 0; parentCol < 3; parentCol++)
        {
            for (int subCol = 0; subCol < 3; subCol++)
            {
                int num = board[parentRow][parentCol][subRow][subCol];
                if (num < 1 || num > 9 || seen[num])
                {
                    return false;
                }
                seen[num] = true;
            }
        }
        return true;
    }

    // checks global column
    private static boolean isValidColumn(int globalCol)
    {
        boolean[] seen = new boolean[10];
        int parentCol = globalCol / 3;
        int subCol = globalCol % 3;
        for (int parentRow = 0; parentRow < 3; parentRow++)
        {
            for (int subRow = 0; subRow < 3; subRow++)
            {
                int num = board[parentRow][parentCol][subRow][subCol];
                if (num < 1 || num > 9 || seen[num])
                {
                    return false;
                }
                seen[num] = true;
            }
        }
        return true;
    }

    // Generates a valid Sudoku board using backtracking
    static void generateSudokuBoard() {
        fillBoard(0, 0, 0, 0);
        // Copy the solved board before masking
        for (int pr = 0; pr < 3; pr++)
            for (int pc = 0; pc < 3; pc++)
                for (int sr = 0; sr < 3; sr++)
                    for (int sc = 0; sc < 3; sc++)
                        solvedBoard[pr][pc][sr][sc] = board[pr][pc][sr][sc];
    }

    private static boolean fillBoard(int pr, int pc, int sr, int sc) {
        if (pr == 3) return true;

        int nextPr = pr, nextPc = pc, nextSr = sr, nextSc = sc + 1;
        if (nextSc == 3) { nextSc = 0; nextSr++; }
        if (nextSr == 3) { nextSr = 0; nextPc++; }
        if (nextPc == 3) { nextPc = 0; nextPr++; }

        List<Integer> nums = new ArrayList<>();
        for (int i = 1; i <= 9; i++) nums.add(i);
        Collections.shuffle(nums);

        for (int num : nums) {
            board[pr][pc][sr][sc] = num;
            if (isPartialValid(pr, pc, sr, sc)) {
                if (fillBoard(nextPr, nextPc, nextSr, nextSc)) return true;
            }
            board[pr][pc][sr][sc] = 0;
        }
        return false;
    }

    // Checks if current placement is valid (partial check)
    private static boolean isPartialValid(int pr, int pc, int sr, int sc) {
        int num = board[pr][pc][sr][sc];
        if (num == 0) return true;

        // Check subgrid
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                if ((r != sr || c != sc) && board[pr][pc][r][c] == num)
                    return false;

        // Check global row
        int globalRow = pr * 3 + sr;
        for (int pcol = 0; pcol < 3; pcol++)
            for (int scol = 0; scol < 3; scol++)
                if (!(pcol == pc && scol == sc) && board[pr][pcol][sr][scol] == num)
                    return false;

        // Check global column
        int globalCol = pc * 3 + sc;
        for (int prow = 0; prow < 3; prow++)
            for (int srow = 0; srow < 3; srow++)
                if (!(prow == pr && srow == sr) && board[prow][pc][srow][sc] == num)
                    return false;

        return true;
    }

    // Removes numbers from the filled board to create a puzzle
    static void maskBoard(int blanks) {
        Random rand = new Random();
        int removed = 0;
        while (removed < blanks) {
            int globalRow = rand.nextInt(9);
            int globalCol = rand.nextInt(9);
            int pr = globalRow / 3, pc = globalCol / 3, sr = globalRow % 3, sc = globalCol % 3;
            if (board[pr][pc][sr][sc] != 0) {
                board[pr][pc][sr][sc] = 0;
                removed++;
            }
        }
    }
}