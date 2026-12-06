import java.util.Comparator;
import java.util.PriorityQueue;

public class leetcode_295 {
    class MedianFinder {
        PriorityQueue<Integer> less_max;
        PriorityQueue<Integer> greater_min;

        public MedianFinder() {
            less_max = new PriorityQueue<>(Comparator.reverseOrder());
            greater_min = new PriorityQueue<>();
        }

        public void addNum(int num) {
            less_max.offer(num);
            if (!greater_min.isEmpty() && less_max.peek() > greater_min.peek()) {
                greater_min.offer(less_max.poll());
            }
            if (less_max.size() > greater_min.size() + 1) {
                greater_min.offer(less_max.poll());
            }
            if (greater_min.size() > less_max.size()) {
                less_max.offer(greater_min.poll());
            }

        }

        public double findMedian() {
            if (less_max.size() == greater_min.size()) {
                return (less_max.peek() + greater_min.peek()) / 2.0;
            }
            return less_max.peek();
        }
    }
}
