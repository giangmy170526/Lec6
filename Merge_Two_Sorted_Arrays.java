
package Lec7_Arrays;

import java.util.Scanner;

public class Merge_Two_Sorted_Arrays {
    /*
    1 3 5
    2 4 6
    -> 
    */
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt() , m = sc.nextInt();
        int[] a1 = new int[n];
        int[] a2 = new int[m];
        for (int i=0 ; i < n; i++){
            a1[i] = sc.nextInt();
        }
        for (int i=0 ; i < m; i++){
            a2[i] = sc.nextInt();
        }
        int a[] = new int[n+m];
        int i = 0 , j = 0 , k = 0;
        while (i < n && j < m){
            if (a1[i] < a2[j]){
                a[k] = a1[i];
                k++;
                i++;
            }
            else {
                a[k] = a2[j];
                k++;
                j++;
            }
        }
        while (i < n){
            a[k] = a1[i];
            i++;
            k++;
        }
        while (j < m){
            a[k] = a2[j];
            j++;
            k++;
        }
        for (int x : a){
            System.out.print(x + " ");
        }
    }
}
