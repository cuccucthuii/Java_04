package HomeWork;

import java.util.Scanner;

public class K2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhập vào số hàng của mảng:  ");
        int row = Integer.parseInt(sc.nextLine());
        System.out.println("Nhập vào số cột của mảng: ");
        int col = Integer.parseInt(sc.nextLine());

        int[][] arr = new int[row][col];

        System.out.println("Nhập các phần tử của mảng: ");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.printf("Phần tử [%d][%d] ", i, j);
                arr[i][j] = Integer.parseInt(sc.nextLine());
            }
        }

        int sumodd = 0; // le
        int sumeven = 0; // chan

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (arr[i][j] % 2 == 0) {
                    sumeven += arr[i][j];
                } else {
                    sumodd += arr[i][j];
                }
            }
        }
        System.out.println("Tong chan: "+sumeven);
        System.out.println("Tong le: "+sumodd);
    }
}
