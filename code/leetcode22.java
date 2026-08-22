import java.util.ArrayList;
import java.util.List;

public class leetcode22 {
    List<String> ans;
    int num;

    public List<String> generateParenthesis(int n) {
        num = n;
        ans = new ArrayList<>();
        dfs(0, 0, 0, new StringBuffer());
        return ans;
    }

    void dfs(int i, int l_num, int r_num, StringBuffer res) {
        if (i == 2 * num) {
            ans.add(new String(res));
            return;
        }
        if (l_num < num) {
            res.append('(');
            dfs(i + 1, l_num + 1, r_num, res);
            res.deleteCharAt(i);
        }
        if (l_num - r_num > 0) {
            res.append(')');
            dfs(i + 1, l_num, r_num + 1, res);
            res.deleteCharAt(i);
        }
    }
}