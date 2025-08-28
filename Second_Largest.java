
package Lec7_Arrays;

import java.util.Scanner;


public class Second_Largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int max1 = a[0];
        for (int i=0 ; i < n; i++){
            a[i] = sc.nextInt();
            if (max1 < a[i]) max1 = a[i];
        }
        int max2 = Integer.MIN_VALUE;
       for (int i=0 ; i < n; i++){
           if (max2 < a[i] && a[i] < max1){
               max2 = a[i];
           }
       }
        System.out.println(max2);
    }
}
