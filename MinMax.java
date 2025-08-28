
package Lec7_Arrays;

import java.util.Scanner;


public class MinMax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int []a = new int[n];
        for (int i=0 ; i < n ; i++){
            a[i] = sc.nextInt();
        }
        int ln = a[0] , nn = a[0];
        for (int i=0 ; i < n; i++){
            if (a[i] > ln) ln = a[i];
            if (a[i] < nn) nn = a[i];
        }
        System.out.println("Max: " + ln + " | " + "Min: " + nn);
        
        
    }
}
