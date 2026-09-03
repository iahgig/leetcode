import java.util.ArrayList;
import java.util.List;

public class leetcode51 {
    boolean[] row;
    boolean[] col;
    boolean[] l1;
    boolean[] l2;
    List<List<String>> ans;
    List<String> res;

    public List<List<String>> solveNQueens(int n) {
        row = new boolean[n];
        col = new boolean[n];
        l1 = new boolean[2 * n - 1];
        l2 = new boolean[2 * n - 1];
        ans = new ArrayList<>();
        res = new ArrayList<>();
        dfs(n, 0, 0, new StringBuffer());
        return ans;
    }

    void dfs(int n, int i, int j, StringBuffer s) {
        if (j == n) {
            if (row[i]) {
                res.add(new String(s));
                dfs(n, i + 1, 0, new StringBuffer());
                res.remove(res.size() - 1);
            }
            return;
        }
        if (i == n) {
            ans.add(new ArrayList<>(res));
            return;
        }
        if (!row[i] && !col[j] && !l1[i + j] && !l2[i - j + n - 1]) {
            row[i] = true;
            col[j] = true;
            l1[i + j] = true;
            l2[i - j + n - 1] = true;
            s.append('Q');
            dfs(n, i, j + 1, s);
            s.deleteCharAt(s.length() - 1);
            row[i] = false;
            col[j] = false;
            l1[i + j] = false;
            l2[i - j + n - 1] = false;
        }
        s.append('.');
        dfs(n, i, j + 1, s);
        s.deleteCharAt(s.length() - 1);
    }
}
