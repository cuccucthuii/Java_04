package Exam;

import java.util.Scanner;

public class SoftDemoLinerSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = {1,3,5,7,9};
        // Tìm phần tử có giá trị là trong mảng
        System.out.println("Nhap gia tri can tim: ");
        int searchValue = Integer.parseInt(sc.nextLine());

        // tìm phần tử có giá trị là searchValue trong mang
        boolean isFound = false;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == searchValue) {
                System.out.printf("Phần tử có chỉ số: %d có giá trị bằng %d ",i, searchValue);
                isFound = true;
                break;
            }
        }
        if (!isFound) {
            System.out.println("Khong tim thay phan tu co gia tri nao bang "+searchValue);
        }
    }
}
