class solveLogic {
    static int[][][][] board = new int[3][3][3][3];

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
        for (int pcol = 0; pcol < 3; pcol++)
            for (int scol = 0; scol < 3; scol++)
                if (!(pcol == pc && scol == sc) && board[pr][pcol][sr][scol] == num)
                    return false;

        // Check global column
        for (int prow = 0; prow < 3; prow++)
            for (int srow = 0; srow < 3; srow++)
                if (!(prow == pr && srow == sr) && board[prow][pc][srow][sc] == num)
                    return false;

        return true;
    }

    // Solves the current board using backtracking
    static boolean solveSudoku() {
        int[] empty = findEmptyCell();
        if (empty == null) {
            return true; // Solved
        }
        int pr = empty[0], pc = empty[1], sr = empty[2], sc = empty[3];
        for (int num = 1; num <= 9; num++) {
            board[pr][pc][sr][sc] = num;
            if (isPartialValid(pr, pc, sr, sc)) {
                if (solveSudoku()) {
                    return true;
                }
            }
            board[pr][pc][sr][sc] = 0;
        }
        return false;
    }

    // Finds the next empty cell; returns {pr, pc, sr, sc} or null if full
    private static int[] findEmptyCell() {
        for (int pr = 0; pr < 3; pr++)
            for (int pc = 0; pc < 3; pc++)
                for (int sr = 0; sr < 3; sr++)
                    for (int sc = 0; sc < 3; sc++)
                        if (board[pr][pc][sr][sc] == 0)
                            return new int[]{pr, pc, sr, sc};
        return null;
    }
}