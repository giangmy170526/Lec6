import java.util.ArrayList;
import java.util.Scanner;

public class Convert {

    public static ArrayList<String> arrayToArrayList(String[] array) {
        ArrayList<String> list = new ArrayList<>();
        for (String element : array) {
            list.add(element);
        }
        return list;
    }
    public static String[] arrayListToArray(ArrayList<String> list) {
        return list.toArray(new String[0]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine(); 
        String[] arr = new String[n];
        System.out.println("Nhap cac phan tu cua mang:");
        for (int i = 0; i < n; i++) {
            System.out.print("Phan tu " + (i+1) + ": ");
            arr[i] = sc.nextLine();
        }
        ArrayList<String> listFromArray = arrayToArrayList(arr);
        System.out.println("Mang -> ArrayList: " + listFromArray);
        System.out.print("Nhap so luong phan tu trong ArrayList: ");
        int m = sc.nextInt();
        sc.nextLine();
        ArrayList<String> list = new ArrayList<>();
        System.out.println("Nhap cac phan tu cua ArrayList:");
        for (int i = 0; i < m; i++) {
            System.out.print("Phan tu " + (i+1) + ": ");
            list.add(sc.nextLine());
        }
        String[] arrayFromList = arrayListToArray(list);
        System.out.println("ArrayList -> Mang: ");
        for (String s : arrayFromList) {
            System.out.print(s + " ");
        }
    }
}
