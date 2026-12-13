
package DSA;

import java.util.Arrays;

public class MedianOfArray {

    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {

        int[] nums3 = new int[nums1.length + nums2.length];

        int index = 0;

        // Copy first array
        for (int i = 0; i < nums1.length; i++) {
            nums3[index++] = nums1[i];
        }

        // Copy second array
        for (int i = 0; i < nums2.length; i++) {
            nums3[index++] = nums2[i];
        }

        // Sort merged array
        Arrays.sort(nums3);

        int mid = nums3.length / 2;

        // Even number of elements
        if (nums3.length % 2 == 0) {
            return (nums3[mid - 1] + nums3[mid]) / 2.0;
        }

        // Odd number of elements
        else {
            return nums3[mid];
        }
    }

    public static void main(String[] args) {

        int[] nums1 = {1, 3};
        int[] nums2 = {2};

        double result = findMedianSortedArrays(nums1, nums2);

        System.out.println(result);
    }
}
