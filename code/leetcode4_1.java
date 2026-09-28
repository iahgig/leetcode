public class leetcode4_1{

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int k = (m + n + 1) >> 1;
        if ((m + n) % 2 == 0) {
            int mid1 = find_kth(nums1, nums2, k);
            int mid2 = find_kth(nums1, nums2, k + 1);
            return (mid1 + mid2) / 2.0;
        }
        return find_kth(nums1, nums2, k);
    }

    int find_kth(int nums1[], int nums2[], int k) {
        int m = nums1.length;
        int n = nums2.length;
        int l1 = 0;
        int l2 = 0;
        while (true) {
            if (l1 == m) {
                return nums2[l2 + k - 1];
            }
            if (l2 == n) {
                return nums1[l1 + k - 1];
            }
            if (k == 1) {
                return Math.min(nums1[l1], nums2[l2]);
            }
            int index1 = Math.min(l1 + k / 2, m) - 1;
            int index2 = Math.min(l2 + k / 2, n) - 1;
            if (nums1[index1] >= nums2[index2]) {
                k -= index2 - l2 + 1;
                l2 = index2 + 1;
            } else {
                k -= index1 - l1 + 1;
                l1 = index1 + 1;
            }
        }
    }
}