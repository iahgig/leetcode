public class leetcode_198 {

    public int rob(int[] nums) {
        int n = nums.length;
        int ans = 0;
        int cur = 0;
        int pre1 = 0;
        int pre2 = 0;
        for (int i = 0; i < n; i++) {
            cur = Math.max(pre1, pre2 + nums[i]);
            pre2 = pre1;
            pre1 = cur;
            ans = Math.max(ans, cur);
        }
        return ans;
    }
}