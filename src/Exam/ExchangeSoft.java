package Exam;

public class ExchangeSoft {
    public static void main(String[] args) {
        int[] numbers = {3,6,1,7,4,9};
        // sắp xếp mảng tăng dần
        for (int i = 0; i < numbers.length - 1; i++) {
            for (int j = i + 1; j < numbers.length ; j++) {
                if (numbers[i] > numbers[j]) {
                    // Đổi chỗ phần tử i vs j
                    int temp = numbers[i];
                    numbers[i] = numbers[j];
                    numbers[j] = temp;
                }
            }
        }
        System.out.println("Sau khi sắp xếp: ");
        for (int i : numbers) {
            System.out.print(i + " ");
            System.out.println("\n");
        }
    }
}
