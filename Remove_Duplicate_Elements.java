

package Lec7_Arrays;

import java.util.ArrayList;
import java.util.Scanner;


public class Remove_Duplicate_Elements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList <Integer> a = new ArrayList<>();
        while (true){
            int temp = sc.nextInt();
            if (temp != 0){
                if (!(a.contains(temp))){
                    a.add(temp);
                }
            }
            else {
                break;
            }
        }
        for (Integer x : a){
            System.out.print(x + " ");
        }
    }
}
