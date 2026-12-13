package DSA;

public class MedianOfArray
{
    public static  double findMedianSortedArrays(int[] nums1, int[] nums2) 
    {
        int nums3[] = new int[nums1.length + nums2.length];

        for(int i = 0; i < nums1.length; i++)
        {
            for(int j = 0; j < nums2.length; j++)
            {
                if(nums1[i] > nums2[j])
                {
                    
                }
            }
        }
    }

    public static void main(String[] args) 
    {
        int[] nums1 = {1, 3};
        int[] nums2 = {2}; 

        double result = findMedianSortedArrays(nums1, nums2);
        System.out.println(result);
    }
    
}
