class Solution {
    public int totalNQueens(int n) {
        char[][] chessboard = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(chessboard[i], '.');
        }
        return helper(n, 0, chessboard);
    }

    public int helper(int n, int r, char[][] chessboard) {
        if (r == n) {
            return 1;
        }
        int count = 0;
        for (int c = 0; c < n; c++) {
            if (canplace(r, c, chessboard)) {
                chessboard[r][c] = 'Q';
                count += helper(n, r + 1, chessboard);
                chessboard[r][c] = '.';
            }
        }
        return count;
    }

    public boolean canplace(int r, int c, char[][] mat) {
        int n = mat.length;
        for (int row = 0; row < r; row++) {
            if (mat[row][c] == 'Q') {
                return false;
            }
        }
        int cr = r - 1;
        int cc = c + 1;
        while (cr >= 0 && cc < n) {
            if (mat[cr][cc] == 'Q') {
                return false;
            }
            cr--;
            cc++;
        }
        cr = r - 1;
        cc = c - 1;
        while (cr >= 0 && cc >= 0) {
            if (mat[cr][cc] == 'Q') {
                return false;
            }
            cr--;
            cc--;
        }
        return true;
    }
}
