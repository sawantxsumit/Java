public class leetArr1 {
    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
       int[] num3 = new int[nums1.length + nums2.length]; 
       System.arraycopy(nums1, 0, num3, 0, nums1.length );
       System.arraycopy(nums2, 0, num3, nums1.length, nums2.length );

       //sorting using insertion sort
       for (int i = 1; i < num3.length; i++) {
        int key = num3[i];
        int j = i - 1;

        // Shift elements greater than key to the right
        while (j >= 0 && num3[j] > key) {
            num3[j + 1] = num3[j];
            j--;
        }
        num3[j + 1] = key;
    }
        System.out.println("The concatenated array after sorting is :");
        for (int k : num3) {
          System.out.print(k+" ");
        }
       int a,b;
       double median;
       if ((num3.length)%2 ==0) {
            a=num3[num3.length/2];
            b=num3[(num3.length/2) - 1];
            return (double)(a+b)/2;
       }
       else{
        return num3[(num3.length)/2];
       }
    }
    public static void main(String[] args) {
        int a[]= {1,3};
        int b[]= {2,4};
        
        double res= findMedianSortedArrays(a,b);
        System.out.println("the median of the two given arrays is "+ res);
    }
}
