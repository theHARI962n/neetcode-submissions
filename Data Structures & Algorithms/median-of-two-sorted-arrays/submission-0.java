
class Solution {

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        // Always binary search on the smaller array
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;

        int half = (m + n + 1) / 2;

        // 00001111 binary search
        int L = -1;
        int R = m + 1;

        while (R - L > 1) {

            int M = L + (R - L) / 2;

            int j = half - M;

            int Aleft = (M == 0)
                    ? Integer.MIN_VALUE : nums1[M - 1];

            int Bright = (j == n)
                    ? Integer.MAX_VALUE : nums2[j];

            if (Aleft > Bright) {
                R = M;
            } else {
                L = M;
            }
        }

        // Last zero gives the correct partition
        int i = L;
        int j = half - i;

        int Aleft = (i == 0)
                ? Integer.MIN_VALUE : nums1[i - 1];

        int Aright = (i == m)
                ? Integer.MAX_VALUE : nums1[i];

        int Bleft = (j == 0)
                ? Integer.MIN_VALUE : nums2[j - 1];

        int Bright = (j == n)
                ? Integer.MAX_VALUE : nums2[j];

        if ((m + n) % 2 == 1) {
            return Math.max(Aleft, Bleft);
        }

        int leftMax = Math.max(Aleft, Bleft);
        int rightMin = Math.min(Aright, Bright);

        return (leftMax + rightMin) / 2.0;
    }
}

