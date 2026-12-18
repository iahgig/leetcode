import java.util.Arrays;

public class leetcode_322 {

    public int coinChange(int[] coins, int amount) {
        int[] f = new int[amount + 1];
        Arrays.fill(f, -1);
        f[0] = 0;
        for (int i = 1; i <= amount; i++) {
            int minn = Integer.MAX_VALUE;
            for (int j = 0; j < coins.length; j++) {
                if (coins[j] <= i && f[i - coins[j]] != -1) {
                    minn = Math.min(minn, f[i - coins[j]]);
                }
            }
            if (minn != Integer.MAX_VALUE) {
                f[i] = minn + 1;
            }
        }
        return f[amount];
    }
}