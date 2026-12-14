public class leetcode_70_1 {
    public int climbStairs(int n) {
        int ans = 1;
        int a = 1;
        int b = 1;
        for (int i = 2; i <= n; i++) {
            ans = a + b;
            b = a;
            a = ans;
        }
        return ans;
    }
}
