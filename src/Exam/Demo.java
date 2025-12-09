package Exam;

import java.util.Arrays;
import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
////        1. Khai bao mang so nguyen gom 5 phan tu
//        int[] arr = new int[5];
//
////        Khai bao mang so thuc gom 6 phan tu
//        float[] numbers = new float[6];
//
////        Khai bao va khoi tao mang so nguyen vs gia tri cac phan tu la: 2 4 6 8
//        int[] nums = {2, 4, 6, 8};
//
////        Nhap gia tri cho cac phan tu cua mang arr
//        for (int i = 0; i < arr.length; i++) {
//            System.out.printf("Nhap vao gia tri [%d] = ", i);
//            arr[i] = Integer.parseInt(sc.nextLine());
//        }
//
////        In ra gia tri cac phan tu cua mang
//        System.out.println("Gia tri cac phan tu");
//        for (int i = 0; i < arr.length; i++) {
//            System.out.printf("Gia tri %d : ", arr[i]);
//        }

        /**
         * BT: Nhap so phan tu mang n va khai bao mang so nguyen gom n phan tu
         * In menu va thuc hien cac chuc nang theo menu
         * 1. Nhap gia tri cac phan tu
         * 2. In cac giaa tri cua phan tu
         * 3. Tinh tong cac phan tu cua mang
         * 4. In ra cac phan tu co chi so le trong mang
         * 5. in ra cac phan tu la so nguyen to trong mang
         * 6. in cac phan tu co gia tri lon nhat va nho nhat trong mang
         * 7. thoat
         */
        int data = 0;
        int[] array = new int[0];
        do {

            System.out.println("MENU");
            System.out.println("1.Nhap gia tri cac phan tu");
            System.out.println("2. In cac giaa tri cua phan tu");
            System.out.println("3. Tinh tong cac phan tu cua mang");
            System.out.println("4. In ra cac phan tu co chi so le trong mang");
            System.out.println("5. in ra cac phan tu la so nguyen to trong mang");
            System.out.println("6. in cac phan tu co gia tri lon nhat va nho nhat trong mang");
            System.out.println("7. thoat");
            System.out.println("**********");
            System.out.println("Lua chon cua ban: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.println("Nhap cac gia tri cua mang: ");
                    data = Integer.parseInt(sc.nextLine());

                    array = new int[data];

                    for (int i = 0; i < array.length; i++) {
                        System.out.printf("Nhap vao gia tri [%d] = ", i);
                        array[i] = Integer.parseInt(sc.nextLine());
                    }
                    break;
                case 2:
                    System.out.println("Cac gia tri phan tu trong mang");
                    for (int i = 0; i < array.length; i++) {
                        System.out.println("Cac gia tri la: " + array[i]);
                    }
                    break;
                case 3:
                    int sum = 0;
                    for (int element : array) {
                        sum += element;
                    }
                    System.out.printf("Tong phan tu cua mang: %d \n", sum);
                    break;
                case 4:
                    System.out.println("Cac so le");
                    for (int i = 0; i < array.length; i++) {
                        if (i % 2 != 0){
                            System.out.println("Cac so le: "+array[i]);
                        }
                    }
                    break;
                case 5:
                    System.out.println("Cac so nguyen to");
                    // duyet cac phan tu cua mang
                    for (int i = 0; i < array.length; i++) {
                        // kiem tra phan tu number[i] co phai so nguyen to khong
                        boolean isPrime = true; // So nguyen to
                        if (array[i] < 2){
                            isPrime = false;
                        }else {
                            for (int j = 2; j <= Math.sqrt(array[i]); j++) {
                                if (array[i] % j == 0){
                                    // j la uoc ngoai 1 va number[i]
                                    isPrime = false;
                                    break;
                                }
                            }
                        }
                        if (isPrime){
                            System.out.printf("%d\t", array[i]);
                        }
                    }

                    break;
                case 6:
                    int min = array[0];
                    int max = array[0];
                    for (int i = 1; i < array.length; i++) {
                        if (array[i] < min){
                            min = array[i];
                        }
                        if (array[i] > max){
                            max = array[i];
                        }
                    }
                    System.out.printf("Gia tri lon nhat: %d - Gia tri nho nhat: %d ", max, min);
                    break;
                case 7:
                    System.exit(0);
                default:
                    System.err.println("404");
            }
        } while (true);
    }
}
