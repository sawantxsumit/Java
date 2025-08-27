public class mergeArr {

    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        
        
        for (int i = 0; i < n; i++) {
            nums1[m]= nums2[i];
            m++;
        }
        int pass=(nums1.length) -1;
        int i=0;
       while (pass>0) {
          if (nums1[i] > nums1[i+1]) {
            nums1[i+1]= nums1[i];
          }
          i++;
          pass--;
       }    
       for (int j : nums1) {
         System.out.print(j+" ");
       }
    }
    public static void main(String[] args) {
        int m=3,n=3;
        int[] nums2={3,5,6};
       // int[] nums1= new int[m+n];
        int nums1[]={1,2,3};
        merge(nums1, m, nums2, n);
        
    }
}
