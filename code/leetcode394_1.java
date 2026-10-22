import java.util.ArrayDeque;
import java.util.Deque;

public class leetcode394_1 {
    public String decodeString(String s) {
        Deque<Character> st = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ']') {
                StringBuffer fold = new StringBuffer();
                StringBuffer unfold = new StringBuffer();
                while (st.peek() != '[') {
                    fold.append(st.pop());
                }
                fold = fold.reverse();
                st.pop();
                int cnt = 0;
                int base = 1;
                while (!st.isEmpty() && st.peek() <= '9' && st.peek() >= '0') {
                    cnt += (st.pop() - '0') * base;
                    base *= 10;
                }
                for (int j = 0; j < cnt; j++) {
                    unfold.append(fold);
                }
                for (int j = 0; j < unfold.length(); j++) {
                    st.push(unfold.charAt(j));
                }
            } else {
                st.push(s.charAt(i));
            }
        }
        StringBuffer res = new StringBuffer();
        while (!st.isEmpty()) {
            res.append(st.pop());
        }
        return res.reverse().toString();
    }
}
