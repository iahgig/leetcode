import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class leetcode131 {
    List<List<String>> ans;
    List<String> res;
    boolean f[][];

    public List<List<String>> partition(String s) {
        int n = s.length();
        ans = new ArrayList<>();
        res = new ArrayList<>();
        f = new boolean[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(f[i], true);
        }
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i + 1; j < n; j++) {
                f[i][j] = (s.charAt(i) == s.charAt(j)) && f[i + 1][j - 1];
            }
        }
        dfs(s, 0);
        return ans;
    }

    void dfs(String s, int start) {
        if (start == s.length()) {
            ans.add(new ArrayList<>(res));
            return;
        }
        for (int end = start; end < s.length(); end++) {
            if (f[start][end]) {
                res.add(new String(s.substring(start, end + 1)));
                dfs(s, end + 1);
                res.removeLast();
            }
        }
    }
}