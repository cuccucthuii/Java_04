package HomeWork;

import java.util.Scanner;

public class G1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap vao so luong phan tu cua mang: ");
        int n = Integer.parseInt(sc.nextLine());
        int[] arr = new int[n];

        System.out.println("Nhap cac phan tu cua mang:");
        for (int i = 0; i < n; i++) {
            System.out.printf("Nhap vao phan tu thu %d : ", i);
            arr[i] = Integer.parseInt(sc.nextLine());
        }

        selectionSoft(arr);

        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.println("Nhap so can tim kiem: ");
        int number = Integer.parseInt(sc.nextLine());

        for (int  i = 0; i < arr.length; i++) {
            if (arr[i] == number) {
                System.out.printf("Tim kiem tuyen tinh: So %d co tai vi tri %d ",number,i);
            }
        }
        System.out.println();

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int mid = (left + right) / 2;
            if (arr[mid] == number) {
                System.out.printf("Tim kiem nhi phan: So %d co tai vi tri %d  ",number,mid);
            }

            if (arr[mid] > number) {
                right = mid - 1;
            } else{
                left = mid + 1;
            }
        }


    }

    public static void selectionSoft(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] > arr[min]) {
                    min = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
    }
}
