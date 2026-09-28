public class leetcode_33 {

    public int search(int[] nums, int target) {
        int n = nums.length;
        int l = 0;
        int r = n - 1;
        int pivot = 0;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (nums[mid] > nums[l]) {
                l = mid;
            } else if (nums[mid] < nums[l]) {
                r = mid - 1;
            } else {
                pivot = nums[l] > nums[r] ? l : r;
                break;
            }
        }
        if (l == r) {
            pivot = l;
        }
        return Math.max(search(nums, 0, pivot, target), search(nums, pivot + 1, n - 1, target));
    }

    public int search(int[] nums, int l, int r, int target) {
        int index = -1;
        while (l <= r) {
            int mid = (l + r) >> 1;
            if (nums[mid] > target) {
                r = mid - 1;
            } else if (nums[mid] < target) {
                l = mid + 1;
            } else {
                index = mid;
                break;
            }
        }
        return index;
    }
}