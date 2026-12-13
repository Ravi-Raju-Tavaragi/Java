package DSA;

import java.util.Arrays;

public class MedianOfArray
{
    public static  double findMedianSortedArrays(int[] nums1, int[] nums2) 
    {

        double result;

        int nums3[] = new int[nums1.length + nums2.length];

        for(int i = 0; i < nums3.length; i++)
        {
            nums3[i] = nums1[i];
        }
        for(int i = 0; i < nums3.length; i++)
        {
            nums3[i] = nums2[i];
        }
        Arrays.sort(nums3);

        if(nums3.length % 2 == 0)
        {
            result = nums3[nums3.length % 2] + nums3[(nums3.length % 2) + 1];
        }
        else
        {
            result = nums3[nums3.length % 2];
        }

        return result;
    }

    public static void main(String[] args) 
    {
        int[] nums1 = {1, 3};
        int[] nums2 = {2}; 

        double result = findMedianSortedArrays(nums1, nums2);
        System.out.println(result);
    }
    
}
