import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class leetcode39 {
    List<List<Integer>> ans;

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        ans = new ArrayList<>();
        Arrays.sort(candidates);
        dfs(candidates, target, new ArrayList<>(), 0);
        return ans;
    }

    void dfs(int[] candidates, int target, List<Integer> res, int index) {
        if (target == 0) {
            ans.add(new ArrayList<>(res));
            return;
        }
        for (int i = index; i < candidates.length; i++) {
            if (target < candidates[i]) {
                return;
            }
            res.add(candidates[i]);
            dfs(candidates, target - candidates[i], res, i);
            res.removeLast();
        }
    }
}
