    
package Lec7_Arrays;

import java.util.Scanner;


public class Swap {
    public static void swap(int[] a , int index1 , int index2 ){
        int temp = a[index1];
        a[index1] = a[index2];
        a[index2] = temp;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i=0 ; i < n; i++){
            a[i] = sc.nextInt();
        }
        System.out.println("Enter 2 index want to change: ");
        int x1 = sc.nextInt() , x2 = sc.nextInt();
        swap(a,x1,x2);
        for(int x : a){
            System.out.print(x + " ");
        }
    }
}
