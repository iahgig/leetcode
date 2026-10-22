import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;

public class leetcode155 {
    class MinStack {
        Deque<Integer> st;
        Deque<Integer> min;

        public MinStack() {
            st = new ArrayDeque<>();
            min = new ArrayDeque<>();
        }

        public void push(int value) {
            st.push(value);
            min.push(Math.min(value, min.isEmpty() ? value : min.peek()));
        }

        public void pop() {
            st.pop();
            min.pop();
        }

        public int top() {
            return st.peek();
        }

        public int getMin() {
            return min.peek();
        }
    }

    /**
     * Your MinStack object will be instantiated and called as such:
     * MinStack obj = new MinStack();
     * obj.push(value);
     * obj.pop();
     * int param_3 = obj.top();
     * int param_4 = obj.getMin();
     */
}
