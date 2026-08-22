import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class leetcode17 {
    Map<Character, String> map;
    List<String> ans = new ArrayList<>();

    public List<String> letterCombinations(String digits) {
        map = new HashMap<>() {
            {
                put('2', "abc");
                put('3', "def");
                put('4', "ghi");
                put('5', "jkl");
                put('6', "mno");
                put('7', "pqrs");
                put('8', "tuv");
                put('9', "wxyz");
            }
        };
        dfs(digits, 0, new StringBuffer());
        return ans;
    }

    void dfs(String didits, int i, StringBuffer res) {
        if (i == didits.length()) {
            ans.add(new String(res));
            return;
        }
        String s = map.get(didits.charAt(i));
        for (int j = 0; j < s.length(); j++) {
            res.append(s.charAt(j));
            dfs(didits, i + 1, res);
            res.deleteCharAt(i);
        }
    }
}