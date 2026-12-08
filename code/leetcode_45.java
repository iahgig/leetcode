public class leetcode_45 {

    public int jump(int[] nums) {
        int n = nums.length;
        int cur = 0;
        int r = nums[cur];
        int count = 0;
        while (r < n - 1) {
            int max_r = r;
            int next = cur;
            for (int i = cur + 1; i <= r; i++) {
                if (i + nums[i] > max_r) {
                    max_r = i + nums[i];
                    next = i;
                }
            }
            cur = next;
            r = max_r;
            count++;
        }
        if (cur < n - 1) {
            count++;
        }
        return count;
    }
}