
package Lec7_Arrays;

import java.util.ArrayList;
import java.util.Scanner;


public class Unlimited_Data_Entry {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList <Integer> a = new ArrayList<>();
        while (true){
            int temp = sc.nextInt();
            if (temp != -1){
            a.add(temp);
            }
            else {
                break;
            }
        }
        long sum = 0;
        for (Integer x : a){
            System.out.println("Numbers entered: " + x + " ");
            sum += x;
        }
        System.out.println(sum);
    }
}
