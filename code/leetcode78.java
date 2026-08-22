import java.util.ArrayList;
import java.util.List;

public class leetcode78 {
    List<List<Integer>> ans;

    public List<List<Integer>> subsets(int[] nums) {
        ans = new ArrayList<>();
        dfs(nums, 0, new ArrayList<>());
        return ans;
    }

    void dfs(int[] nums, int i, List<Integer> res) {
        if (i == nums.length) {
            ans.add(new ArrayList<>(res));
            return;
        }
        dfs(nums, i + 1, res);
        res.add(nums[i]);
        dfs(nums, i + 1, res);
        res.removeLast();
    }
}