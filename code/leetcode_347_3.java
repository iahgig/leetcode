import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class leetcode_347_3 {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int n = nums.length;
        int[] ans = new int[k];
        for (int i = 0; i < n; i++) {
            map.merge(nums[i], 1, Integer::sum);
        }
        int max_fre = Collections.max(map.values());
        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i <= max_fre; i++) {
            buckets.add(new ArrayList<>());
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int num = entry.getKey();
            int fre = entry.getValue();
            buckets.get(fre).add(num);
        }
        int j = 0;
        for (int i = max_fre; i > 0 && j < k; i--) {
            for (int num : buckets.get(i)) {
                ans[j++] = num;
                if (j == k) {
                    break;
                }
            }
        }
        return ans;
    }
}
