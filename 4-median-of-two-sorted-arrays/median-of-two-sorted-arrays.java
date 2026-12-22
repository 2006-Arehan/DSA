class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length)
            return findMedianSortedArrays(nums2, nums1);

        int m = nums1.length, n = nums2.length;
        int left = 0, right = m;

        while (left <= right) {
            int i = (left + right) / 2;
            int j = (m + n + 1) / 2 - i;

            int aLeft = i == 0 ? Integer.MIN_VALUE: nums1[i-1];
            int bLeft = j == 0 ? Integer.MIN_VALUE : nums2[j - 1];
            int bRight = j == n ? Integer.MAX_VALUE : nums2[j];
            int aRight = i== m ? Integer.MAX_VALUE : nums1[i];

            if (aLeft <= bRight && bLeft <= aRight) {
                if ((m + n) % 2 == 0)
                    return (Math.max(aLeft, bLeft) + Math.min(aRight, bRight)) / 2.0;
                return Math.max(aLeft, bLeft);
            } else if (aLeft > bRight) {
                right = i - 1;
            } else {
                left = i + 1;
            }
}
        return 0.0;
}
}          