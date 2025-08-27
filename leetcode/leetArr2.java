// You are given an integer array height of length n. There are n vertical lines drawn such that the two endpoints of the ith line are (i, 0) and (i, height[i]).

// Find two lines that together with the x-axis form a container, such that the container contains the most water.

// Return the maximum amount of water a container can store.

//first find the max and second max element of the array
// then find the index of those two elements
//subtract the greater index with lower index to find the breadth of the container
// take the second max element as the length of the container
public class leetArr2 {
    public static int maxArea(int[] height)
    {
        int max=Integer.MIN_VALUE;
        int Smax=Integer.MIN_VALUE;
        int mIndex=0,smIndex=0,breadth=0;


        for (int i = 0; i < height.length; i++) {
            //to find max elemnet
            if (height[i] > max) {
                Smax= max;
                max= height[i];
                mIndex=i+1;
            }
            //to find second max element
            else if (height[i] > Smax && height[i] < max ) 
            {
                    Smax= height[i];
                    smIndex=i+1;
                }
                //in case there are only two elemnts in the array and both are same
                else if (Smax== Integer.MIN_VALUE) {       
                    Smax= max;
                    smIndex=i+1;
            }
        }

        //area of the container
       System.out.println(max);
       System.out.println(Smax);
       System.out.println(mIndex);
       System.out.println(smIndex);
       // to find the breadth of the container
        if (smIndex>mIndex) {
          breadth= smIndex- mIndex;
        }
        else{
         breadth= mIndex-smIndex;
        }
        int area= Smax*breadth;
        return area;
    }
    public static void main(String[] args) {
        int arr[]={1,3,4,5,4};
        int res= maxArea(arr);
        System.out.println("the area of the container is :"+res);
    }
}
