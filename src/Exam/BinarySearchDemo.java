package Exam;

import java.util.Scanner;

public class BinarySearchDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = {1,3,5,7,9,10,12};
        int left = 0;
        int right = numbers.length-1;
        int mid;
        System.out.println("Nhap vao gia tri can tim: ");
        int searchValue = Integer.parseInt(sc.nextLine());
        do {
            mid = (left+right)/2;
            if (numbers[mid] > searchValue) {
                // Tìm mảng bên trái
                right = mid - 1;
            }

            if (numbers[mid] < searchValue) {
                // Tìm mảng bên phải
                left = mid + 1;

            }

        }while(numbers[mid] != searchValue && left < right);
        if (searchValue == numbers[mid]) {
            System.out.printf("Tìm thấy phần tử có chỉ số %d có giá trị bằng %d\n", mid, searchValue);
        }else{
            System.out.println("Không tìm thấy phần tử nào có giá trị bằng "+searchValue);
        }
    }
}
