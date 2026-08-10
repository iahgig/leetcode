import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class leetcode46_2 {
    List<Integer> list;
    List<Integer> cur;
    List<List<Integer>> res;

    public List<List<Integer>> permute(int[] nums) {
        list = new ArrayList<>();
        for (int num : nums) {
            list.add(num);
        }
        res = new ArrayList<>();
        dfs(list, 0);
        return res;
    }

    void dfs(List<Integer> list, int i) {
        if (i == list.size()) {
            res.add(new ArrayList<>(list));
            return;
        }
        for (int j = i; j < list.size(); j++) {
            Collections.swap(list, i, j);
            dfs(list, i + 1);
            Collections.swap(list, i, j);
        }
    }
}
