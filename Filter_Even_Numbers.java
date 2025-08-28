
package Lec7_Arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class Filter_Even_Numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int []a = new int[n];
        ArrayList<Integer> arr = new ArrayList<>();
        for (int i=0 ; i < n ; i++){
            a[i] = sc.nextInt();
            if (a[i] % 2 == 0) arr.add(a[i]);
        }
        for (Integer x : arr){
            System.out.print(x);
        }
    }
}
