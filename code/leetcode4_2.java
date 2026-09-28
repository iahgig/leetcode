public class leetcode4_2 {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        if (m > n) {
            return findMedianSortedArrays(nums2, nums1);
        }
        int l = 0;
        int r = m;
        int mid1 = 0;
        int mid2 = 0;
        while (l <= r) {
            int i = (l + r) >> 1;
            int j = (m + n + 1) / 2 - i;
            int prei = i == 0 ? Integer.MIN_VALUE : nums1[i - 1];
            int prej = j == 0 ? Integer.MIN_VALUE : nums2[j - 1];
            int curi = i == m ? Integer.MAX_VALUE : nums1[i];
            int curj = j == n ? Integer.MAX_VALUE : nums2[j];
            if (prei > curj) {
                r = i - 1;
            } else if (prej > curi) {
                l = i + 1;
            } else {
                mid1 = Math.max(prei, prej);
                mid2 = Math.min(curi, curj);
                break;
            }
        }
        return (m + n) % 2 == 0 ? (mid1 + mid2) / 2.0 : mid1;
    }
}
