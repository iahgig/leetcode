import java.util.ArrayDeque;
import java.util.Deque;

public class leetcode84 {

    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] l = new int[n];
        int[] r = new int[n];
        Deque<Integer> st = new ArrayDeque<>();
        int pre = 0;
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && heights[i] < heights[st.peek()]) {
                l[i] += l[st.peek()] + 1;
                r[st.peek()] += pre;
                pre = r[st.pop()] + 1;
            }
            if (!st.isEmpty()) {
                r[st.peek()] += pre;
            }
            st.push(i);
            pre = 0;
        }
        while (!st.isEmpty()) {
            r[st.peek()] += pre;
            pre = r[st.pop()] + 1;
        }
        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, heights[i] * (l[i] + r[i] + 1));
        }
        return ans;
    }
}