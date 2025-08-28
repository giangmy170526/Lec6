package Lec7_Arrays;

import java.util.Scanner;

public class Character_Frequency_Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int[] a = new int[26];
        for (int i = 0; i < s.length(); i++) {
            char z = s.charAt(i);
            if (z >= 'a' && z <= 'z') {
                a[z - 'a']++;
            }
        }

        for (int i = 0; i < 26; i++) {
            if (a[i] > 0) {
                System.out.println((char)(i + 'a') + " : " + a[i]);
            }
        }
    }
}
