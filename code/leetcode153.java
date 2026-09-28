public class leetcode153 {
    public int findMin(int[] nums) {
        int l = 0;
        int r = nums.length - 1;
        int index = 0;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (nums[mid] < nums[r]) {
                r = mid;
            } else if (nums[mid] > nums[r]) {
                l = mid + 1;
            } else {
                index = nums[l] < nums[r] ? l : r;
                break;
            }
        }
        if (l == r) {
            index = l;
        }
        return nums[index];
    }
}