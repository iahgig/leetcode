import java.util.ArrayDeque;
import java.util.Deque;

public class leetcode394_2 {
    class Solution {
        public String decodeString(String s) {
            Deque<Integer> numStack = new ArrayDeque<>();
            Deque<StringBuffer> strStack = new ArrayDeque<>();
            int cnt = 0;
            StringBuffer str = new StringBuffer();
            for (char c : s.toCharArray()) {
                if (Character.isDigit(c)) {
                    cnt *= 10;
                    cnt += c - '0';
                } else if (c == '[') {
                    numStack.push(cnt);
                    cnt = 0;
                    strStack.push(new StringBuffer(str));
                    str.setLength(0);
                } else if (c == ']') {
                    int repeat = numStack.pop();
                    StringBuffer unfold = strStack.pop();
                    for (int i = 0; i < repeat; i++) {
                        unfold.append(str);
                    }
                    str = unfold;
                } else {
                    str.append(c);
                }
            }
            return str.toString();
        }
    }
}
