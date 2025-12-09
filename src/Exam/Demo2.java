package Exam;

import java.util.Scanner;

public class Demo2 {
    public static void main(String[] args) {
//        1. Khai bao mang so nguyen 2 chieu gom 3 row vs 4 cot
        int[][] numbers = new int[3][4];
//        2. Nhap gia tri cac phan tu
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < numbers.length; i++) { // so dong
            for (int j = 0; j < numbers[i].length; j++) {
                System.out.printf("Number: [%d] [%d] = ",i,j);
                numbers[i][j] = Integer.parseInt(sc.nextLine());
            }
        }

//        3. In cac gia tri cac phan tu cua mang 2 chieu theo ma tran
        System.out.println("Cac gia tri trong mang 2 chieu la");
        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers[i].length; j++) {
                System.out.printf("%5d", numbers[i][j]);
            }
            System.out.printf("\n");
        }
    }
}
