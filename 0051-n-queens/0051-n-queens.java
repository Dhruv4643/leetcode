class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] chessboard = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(chessboard[i], '.');
        }
        helper(n, 0, ans, chessboard);
        return ans;
    }
    public void helper(int n, int r, List<List<String>> ans, char[][] chessboard) {
        if (r == n) {
            List<String> sub = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                sub.add(new String(chessboard[i]));
            }
            ans.add(sub);
            return;
        }
        for (int c = 0; c < n; c++) {
            if (canplace(r, c, chessboard)) {
                chessboard[r][c] = 'Q';
                helper(n, r + 1, ans, chessboard);
                chessboard[r][c] = '.';  
            }
        }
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
