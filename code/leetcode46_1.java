import java.util.ArrayList;
import java.util.List;

public class leetcode46_1 {

    boolean[] vis;
    List<Integer> cur;
    List<List<Integer>> res;

    public List<List<Integer>> permute(int[] nums) {
        res = new ArrayList<>();
        vis = new boolean[nums.length];
        cur = new ArrayList<>();
        dfs(nums);
        return res;
    }

    void dfs(int[] nums) {
        if (cur.size() == nums.length) {
            res.add(new ArrayList<>(cur));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (!vis[i]) {
                vis[i] = true;
                cur.add(nums[i]);
                dfs(nums);
                vis[i] = false;
                cur.removeLast();
            }
        }
    }
}