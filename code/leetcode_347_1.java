import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class leetcode_347_1 {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int n = nums.length;
        int[] ans = new int[k];
        for (int i = 0; i < n; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        PriorityQueue<int[]> que = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int num = entry.getKey();
            int fre = entry.getValue();
            if (que.size() < k) {
                que.offer(new int[] { num, fre });
            } else {
                if (que.peek()[1] < fre) {
                    que.poll();
                    que.offer(new int[] { num, fre });
                }
            }
        }
        for (int i = 0; i < k; i++) {
            ans[i] = que.poll()[0];
        }
        return ans;
    }
}