class Solution {
    public int solve(int row, int col, int m, int n, int[][] matrixCount) {
        if (row >= m || col >= n)
            return 0;
        if (matrixCount[row][col] != 0)
            return matrixCount[row][col];
        int bottom = solve(row + 1, col, m, n, matrixCount);
        int right = solve(row, col + 1, m, n, matrixCount);
        return matrixCount[row][col] = bottom + right;
    }

    public int uniquePaths(int m, int n) {
        int[][] matrixCount = new int[m][n];
        matrixCount[m - 1][n - 1] = 1;
        return solve(0, 0, m, n, matrixCount);
    }
}