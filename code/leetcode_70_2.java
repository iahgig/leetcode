public class leetcode_70_2 {
    public int climbStairs(int n) {
        int[][] m = { { 1, 1 }, { 1, 0 } };
        int[][] f = { { 1 }, { 0 } };
        m = powMul(m, n);
        int[][] ans = Mul(m, f);
        return ans[0][0];
    }

    public int[][] Mul(int[][] x, int[][] y) {
        int r = x.length;
        int s = x[0].length;
        int t = y[0].length;
        int[][] res = new int[r][t];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < t; j++) {
                for (int k = 0; k < s; k++) {
                    res[i][j] += x[i][k] * y[k][j];
                }

            }
        }
        return res;
    }

    public int[][] powMul(int[][] x, int n) {
        int[][] res = { { 1, 0 }, { 0, 1 } };
        while (n > 0) {
            if ((n & 1) == 1) {
                res = Mul(res, x);
            }
            x = Mul(x, x);
            n >>= 1;
        }
        return res;
    }
}
