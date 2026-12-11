import java.util.ArrayList;
import java.util.List;

public class leetcode_763 {

    public List<Integer> partitionLabels(String s) {
        int l = 0;
        int r = 0;
        int n = s.length();
        int[] last = new int[26];
        for (int i = 0; i < n; i++) {
            last[s.charAt(i) - 'a'] = i;
        }
        List<Integer> res = new ArrayList<Integer>();
        while (l < n) {
            r = last[s.charAt(l) - 'a'];
            for (int j = l + 1; j <= r; j++) {
                r = Math.max(r, last[s.charAt(j) - 'a']);
            }
            res.add(r - l + 1);
            l = r + 1;
        }
        return res;
    }
}