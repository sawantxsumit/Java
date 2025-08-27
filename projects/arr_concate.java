import java.util.*;
public class arr_concate {
    public static void main(String[] args) {
        int a1[]= {1,2 , 4, 5};
        int a2[]= {44,54,6, 7};
        for (int i : a2) {
            System.out.print(i+" ");
        }
        System.out.println();
        for (int i : a1) {
            System.out.print(i+" ");
        }
        int a3[]= new int[a1.length() + a2.length()];
        for (int i = 0; i < a3.length; i++) {
            if (i<a1.length()) {
                a3[i]=a1[i];
            }
            else
            {
                a3[i]= a2[i-a1.length];
            }
        }
        for (int i : a3) {
            System.out.println(i+" ");
        }

    }
}
