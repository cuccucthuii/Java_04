package HomeWork;

import java.util.Arrays;
import java.util.Scanner;

public class K1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhap so luong phan tu mang:  ");
        int n = Integer.parseInt(sc.nextLine());

        int[] arr = new int[n];

        System.out.println("Nhap cac phan tu cua mang: ");
        for (int i = 0; i < n; i++) {
            System.out.println("Phan tu thu "+ (i + 1) +"la: ");
            arr[i] = Integer.parseInt(sc.nextLine());
        }

        System.out.println("Mang truoc khi soft: "+ Arrays.toString(arr));

        bubbleSort(arr);

        System.out.println("Mang sau khi soft: "+ Arrays.toString(arr));

    }

    public static void bubbleSort(int[] arr){
        int n = arr.length;
        boolean swaped;

        for (int i = 0; i < n-1; i++) { // n-1 la gia tri cuoi mang
            swaped = false;
            for (int j = 0; j < n-i-1; j++) { //
                if (arr[j] < arr[j+1]) {
                    // hoan doi vi tri trong mang
                    int temp = arr[j]; // tao bien tam de luu gia tri tam thoi
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swaped = true;
                }
            }
            if (!swaped) {
                break; // khong co hoan doi gia tri
            }
        }

    }
}
