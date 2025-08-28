package Lec7_Arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class List_To_Do {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> jobList = new ArrayList<>();
        while (true) {
            System.out.println("0.Out");
            System.out.println("1.Add");
            System.out.println("2.View all");
            System.out.println("3.Remove");
            System.out.print("Nhap hanh dong: ");
            int n = sc.nextInt();
            if (n == 0) {
                break;
            } else if (n == 1) {
                sc.nextLine();
                String cv = sc.nextLine();
                jobList.add(cv);
            } else if (n == 2) {
                for (String x : jobList) {
                    System.out.println(x);
                }
            } else if (n == 3) {
                System.out.println("Xoa cong viec o vi tri thu: ");
                int z = sc.nextInt();
                jobList.remove(z);
            } else {
                System.out.println("Nhap sai");
            }
        }
    }
}
