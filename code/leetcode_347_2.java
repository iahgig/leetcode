import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class leetcode_347_2 {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int n = nums.length;
        int[] ans = new int[k];
        for (int i = 0; i < n; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        int fre[] = new int[map.size()];
        int i = 0;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            fre[i++] = entry.getValue();
        }
        int fre_kth = quickseleck(fre, 0, fre.length, k);
        i = 0;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() >= fre_kth) {
                ans[i++] = entry.getKey();
            }
        }
        return ans;
    }

    public int selectpivot(int nums[], int l, int r) {
        if (r - l == 1) {
            return nums[l];
        }
        int n = r - l;
        int groupnum = (n + 4) / 5;
        int[] medians = new int[groupnum];
        for (int i = 0; i < groupnum; i++) {
            int start = l + i * 5;
            int end = Math.min(start + 5, r);
            Arrays.sort(nums, start, end);
            medians[i] = nums[(start + end - 1) / 2];
        }
        return selectpivot(medians, 0, medians.length);
    }

    public int quickseleck(int[] nums, int l, int r, int k) {
        int pivot = selectpivot(nums, l, r);
        int i = l;
        int less = l;
        int greater = r - 1;
        while (i <= greater) {
            if (nums[i] > pivot) {
                swap(nums, i, greater--);
            } else if (nums[i] < pivot) {
                swap(nums, i++, less++);
            } else {
                i++;
            }
        }
        int equalnum = greater - less + 1;
        int greaternum = r - greater - 1;
        int pivot_lth = greaternum + 1;
        int pivot_rth = greaternum + equalnum;
        if (k > pivot_rth) {
            return quickseleck(nums, l, less, k - pivot_rth);
        } else if (k < pivot_lth) {
            return quickseleck(nums, greater + 1, r, k);
        } else {
            return nums[less];
        }
    }

    public void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
