
package Lec7_Arrays;

import java.util.Arrays;
import java.util.Scanner;


public class SortAndSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
        for(int i=0 ; i < 5; i++){
            a[i] = sc.nextInt();
        }
        Arrays.sort(a);
        for (int x : a){
            System.out.print(x + " ");
        }
        System.out.println("");
        System.out.println("Enter number to find : ");
        int z = sc.nextInt();
        boolean check = false;
        for (int i=0 ; i < 5 ; i++){
            if (a[i] == z){
                System.out.println("The number " + z + " was found at index " + i);
                check = false;
                break;
            }
            else check = true;
        }
        if (check) System.out.println("Khong co gia tri " + z );
    }
}
