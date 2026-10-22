import java.util.ArrayDeque;
import java.util.Deque;

public class leetcode20 {

    public boolean isValid(String s) {
        Deque<Character> st = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '[' || c == '(' || c == '{') {
                st.push(c);
            } else {
                if (st.isEmpty()) {
                    return false;
                }
                if (c == ')' && st.pop() != '(') {
                    return false;
                }
                if (c == '}' && st.pop() != '{') {
                    return false;
                }
                if (c == ']' && st.pop() != '[') {
                    return false;
                }
            }
        }
        return st.isEmpty();
    }
}