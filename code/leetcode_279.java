public class leetcode_279 {

    public int numSquares(int n) {
        int[] f = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int ans = Integer.MAX_VALUE;
            for (int j = 1; j * j <= i; j++) {
                ans = Math.min(f[i - j * j], ans);
            }
            f[i] = ans + 1;
        }
        return f[n];
    }
}