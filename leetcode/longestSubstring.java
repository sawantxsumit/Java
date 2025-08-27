import java.util.HashSet;


//wrong logic

public class longestSubstring {
    public static void main(String[] args) {
        String str= "abcabcbb";
        int count=0;
        int prevCount[]= new int[10];
        int i,j=0, max=0;
        for (i = 0; i < (str.length()-1); i++) {
            
            if (str.charAt(i) != str.charAt(i+1)) {
                count++;
            }
            else{
                
                prevCount[j]=count;
                j++;
                count=0;
            }
            
        }
        for (int k = 0; k < 9; k++) {
            if (max > prevCount[k]) {
                max= prevCount[k];
            }
           // System.out.print(prevCount[k] +" ");
        }
        System.out.println("the length of largest substring is "+ (max+1));
    }
}
