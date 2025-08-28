
package Lec7_Arrays;

import java.util.ArrayList;
import java.util.Scanner;


public class Remove {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> a = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            a.add(sc.nextInt());
        }

        for (int i = a.size() - 1; i >= 0; i--) {
            if (a.get(i) > 50) {
                a.remove(i);
            }
        }
        for (int x : a){
            System.out.print(x + " ");
        }
    }
}
