
package DSA;

import java.util.Arrays;

public class MedianOfArray {

    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {

        int[] nums3 = new int[nums1.length + nums2.length];

        int index = 0;

        // Copy first array
        for (int i = 0; i < nums1.length; i++) 
        {
            nums3[index++] = nums1[i];
        }

        // Copy second array
        for (int i = 0; i < nums2.length; i++) 
        {
            nums3[index++] = nums2[i];
        }

        // Sort merged array
        Arrays.sort(nums3);

        int mid = nums3.length / 2;

        // Even number of elements
        if (nums3.length % 2 == 0)
        {
            return (nums3[mid - 1] + nums3[mid]) / 2.0;
        }

        // Odd number of elements
        else 
        {
            return nums3[mid];
        }
    }


    public static double findMedianSortedArrays2(int[] nums1, int[] nums2) {

        // Always perform binary search on smaller array
        if (nums1.length > nums2.length) 
        {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;

        int low = 0;
        int high = m;

        while (low <= high) 
        {

            int partition1 = (low + high) / 2;
            int partition2 = (m + n + 1) / 2 - partition1;

            int maxLeft1 = (partition1 == 0)
                    ? Integer.MIN_VALUE : nums1[partition1 - 1];

            int minRight1 = (partition1 == m)
                    ? Integer.MAX_VALUE : nums1[partition1];

            int maxLeft2 = (partition2 == 0)
                    ? Integer.MIN_VALUE : nums2[partition2 - 1];

            int minRight2 = (partition2 == n)
                    ? Integer.MAX_VALUE : nums2[partition2];

            // Correct partition found
            if (maxLeft1 <= minRight2 && maxLeft2 <= minRight1) 
            {

                if ((m + n) % 2 == 0) 
                {
                    return (Math.max(maxLeft1, maxLeft2)
                          + Math.min(minRight1, minRight2)) / 2.0;
                }

                return Math.max(maxLeft1, maxLeft2);
            }

            // Move binary search left
            else if (maxLeft1 > minRight2) 
            {
                high = partition1 - 1;
            }

            // Move binary search right
            else 
            {
                low = partition1 + 1;
            }
        }

        return 0.0;
    }

    public static void main(String[] args) {

        int[] nums1 = {1, 3};
        int[] nums2 = {2};

        double result = findMedianSortedArrays(nums1, nums2);

        System.out.println(result);
    }
}
