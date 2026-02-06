/**
 * Problem: Median of Two Sorted Arrays (LeetCode 4).
 * Fix Note: Used 2.0 division for even-length merged arrays so decimal medians (e.g. 4.5) are preserved.
 * Time Complexity: O((n + m)^2) | Space Complexity: O(n + m)
 */
public class MedianOfTwoSortedArrays {

    static double medianOfSortedArray(int[] nums1, int[] nums2) {
        for (int i = 0; i < nums1.length - 1; i++) {
            for (int j = 0; j < nums1.length - 1; j++) {
                if (nums1[j] > nums1[j + 1]) {
                    int swap = nums1[j];
                    nums1[j] = nums1[j + 1];
                    nums1[j + 1] = swap;
                }
            }
        }

        for (int i = 0; i < nums2.length - 1; i++) {
            for (int j = 0; j < nums2.length - 1; j++) {
                if (nums2[j] > nums2[j + 1]) {
                    int swap = nums2[j];
                    nums2[j] = nums2[j + 1];
                    nums2[j + 1] = swap;
                }
            }
        }

        int ans[] = new int[nums1.length + nums2.length];

        for (int i = 0; i < nums1.length; i++) {
            ans[i] = nums1[i];
        }

        for (int i = 0; i < nums2.length; i++) {
            ans[nums1.length + i] = nums2[i];
        }

        for (int i = 0; i < ans.length - 1; i++) {
            for (int j = 0; j < ans.length - 1; j++) {
                if (ans[j] > ans[j + 1]) {
                    int swap = ans[j];
                    ans[j] = ans[j + 1];
                    ans[j + 1] = swap;
                }
            }
        }

        int size = ans.length;
        double median;
        if (size % 2 == 0) {
            median = (ans[(size / 2) - 1] + ans[(size / 2)]) / 2.0;
        } else {
            median = ans[size / 2];
        }

        return median;
    }

    public static void main(String[] args) {
        int nums1[] = {2, 3, 4, 5, 6, 1};
        int nums2[] = {7, 9, 8, 0};
        double ans = medianOfSortedArray(nums1, nums2);
        System.out.println(ans);
    }
}
