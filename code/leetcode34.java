public class leetcode34 {

    public int[] searchRange(int[] nums, int target) {
        int l = 0;
        int r = nums.length - 1;
        int[] ans = new int[] { -1, -1 };
        while (l <= r) {
            int mid = (l + r) >> 1;
            if (nums[mid] < target) {
                l = mid + 1;
            } else if (nums[mid] > target) {
                r = mid - 1;
            } else {
                ans[0] = mid;
                ans[1] = mid;
                break;
            }
        }
        int ll = l;
        int rr = ans[0] - 1;
        while (ll <= rr) {
            int mid = (ll + rr) >> 1;
            if (nums[mid] == target) {
                rr = mid - 1;
                ans[0] = mid;
            } else {
                ll = mid + 1;
            }
        }
        ll = ans[1] + 1;
        rr = r;
        while (ll <= rr) {
            int mid = (ll + rr) >> 1;
            if (nums[mid] == target) {
                ll = mid + 1;
                ans[1] = mid;
            } else {
                rr = mid - 1;
            }
        }
        return ans;
    }
}