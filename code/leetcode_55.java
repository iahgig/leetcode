public class leetcode_55 {

    public boolean canJump(int[] nums) {
        int n = nums.length;
        int r = nums[0];
        for (int i = 0; i <= r && r < n - 1; i++) {
            r = Math.max(r, i + nums[i]);
        }
        if (r < n - 1) {
            return false;
        }
        return true;
    }
}