import java.util.Arrays;

public class leetcode_215 {

    public int findKthLargest(int[] nums, int k) {
        int n = nums.length;
        return findKthLargest(nums, 0, n, k);
    }

    public int findKthLargest(int[] nums, int l, int r, int k) {
        if (r - l == 1) {
            return nums[l];
        }
        int pivotvalue = selectpivot(nums, l, r);
        int less = l;
        int greater = r - 1;
        int i = l;
        while (i <= greater) {
            if (nums[i] < pivotvalue) {
                swap(nums, i++, less++);
            } else if (nums[i] > pivotvalue) {
                swap(nums, i, greater--);
            } else {
                i++;
            }
        }
        int greater_num = r - greater - 1;
        int notless_num = r - less;
        if (k <= notless_num && k > greater_num) {
            return nums[less];
        } else if (k <= greater_num) {
            return findKthLargest(nums, greater + 1, r, k);
        } else {
            return findKthLargest(nums, l, less, k - notless_num);
        }
    }

    public int selectpivot(int[] nums, int l, int r) {
        if (r - l == 1) {
            return nums[l];
        }
        int groupnum = (r - l + 4) / 5;
        int[] medians = new int[groupnum];
        for (int i = 0; i < groupnum; i++) {
            int start = l + i * 5;
            int end = Math.min(start + 5, r);
            Arrays.sort(nums, start, end);
            medians[i] = nums[(start + end - 1) / 2];
        }
        return selectpivot(medians, 0, medians.length);
    }

    public void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}