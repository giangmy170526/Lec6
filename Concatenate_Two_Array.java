
package Lec7_Arrays;

import java.util.Scanner;


public class Concatenate_Two_Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int []a1 = new int[n1];
        int []a2 = new int[n2];
        int []a = new int[n1+n2];
        for (int i=0 ; i < n1; i++){
            a1[i] = sc.nextInt();
            a[i] = a1[i];
        }
        for (int i=0 ; i < n2; i++){
            a2[i] = sc.nextInt();
            a[n1+i] = a2[i];
        }
        for (int x : a){
            System.out.print(x + " ");
        }
    }
}
