package HomeWork;

import java.util.Scanner;

public class G2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap vao so luong gia tri trong mang: ");
        int n = Integer.parseInt(sc.nextLine());

        if (n <= 0){
            System.err.println("mang rong khong co phan tu");
            return;
        }

        int[] arr = new int[n];


        System.out.println("Nhap gia tri mang");
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("Nhap gia tri thu %d: ", i);
            arr[i] = Integer.parseInt(sc.nextLine());
        }

        for (int num : arr) {
            if (num % 2 == 0){
                System.out.print(num + " ");
            }
        }
        for (int num : arr) {
            if (num % 2 != 0){
                System.out.print(num + " ");
            }
        }
    }

}
