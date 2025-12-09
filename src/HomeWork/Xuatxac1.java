package HomeWork;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Xuatxac1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhap so luong sinh vien: ");
        int stu = Integer.parseInt(sc.nextLine());
        float[] arr = new float[stu];
        int count = 0;
        float sum = 0;
        float dtb = 0;
        float max = 0;
        float min = 0;
        int tb = 0;
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("Nhap diem sinh vien thu %d: ", i + 1);
            arr[i] = Float.parseFloat(sc.nextLine());
            count++;
        }


        do {
            System.out.println("--- QUAN LY DIEM DINH VIEN ---");
            System.out.println("1. Xem tất cả điểm sinh viên");
            System.out.println("2. Sắp xếp điểm sinh viên");
            System.out.println("3. Tìm kiếm điểm");
            System.out.println("4. Thống kê điểm");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Điểm sinh viên");
                    for (float num : arr) {
                        System.out.print(num + " ");
                    }
                    System.out.println();
                    break;
                case 2:
                    System.out.println("1. Sắp xếp tăng dần");
                    System.out.println("2. Sắp xếp giảm dần");
                    System.out.print("Lựa chọn của bạn: ");
                    int choice2 = Integer.parseInt(sc.nextLine());
                    switch (choice2) {
                        case 1:
                            for (int i = 0; i < arr.length - 1; i++) {
                                for (int j = 0; j < arr.length - i - 1; j++) {
                                    if (arr[j] > arr[j + 1]) {
                                        float temp = arr[j];
                                        arr[j] = arr[j + 1];
                                        arr[j + 1] = temp;
                                    }
                                }
                            }
                            System.out.println("Sắp xếp tăng dần");
                            for (float num : arr) {
                                System.out.print(num + " ");
                            }
                            System.out.println();
                            break;
                        case 2:
                            for (int i = 0; i < arr.length - 1; i++) {
                                for (int j = 0; j < arr.length - i - 1; j++) {
                                    if (arr[j] < arr[j + 1]) {
                                        float temp = arr[j];
                                        arr[j] = arr[j + 1];
                                        arr[j + 1] = temp;
                                    }
                                }
                            }
                            System.out.println("Sắp xếp giảm dần");
                            for (float num : arr) {
                                System.out.print(num + " ");
                            }
                            System.out.println();
                            break;
                        default:
                            System.out.println("404");
                    }
                    break;
                case 3:
                    System.out.println("Nhập vào điểm cần tìm: ");
                    float num = Float.parseFloat(sc.nextLine());
                    boolean swaped = false;

                    for (int i = 0; i < arr.length ; i++) {
                        if (arr[i] == num){
                            System.out.printf("Tìm kiếm tuyến tính: Tìm thấy %.1f ở vị trí %d",num, i);
                            System.out.println();
                            swaped = true;
                        }
                    }
                    int left = 0;
                    int right = arr.length - 1;

                    while (left <= right) {
                        int mid = (left + right) / 2;
                        if (arr[mid] == num) {
                            System.out.printf("Tìm kiếm nhị phân: Tìm thấy %.1f ở vị trí %d",num, mid);
                            System.out.println();
                            swaped = true;
                        }
                        if (arr[mid] < num) {
                            left = mid + 1;
                        }else{
                            right = mid - 1;
                        }
                    }
                    if (!swaped) {
                        System.out.println("Không tìm thấy điểm sinh viên!");
                    }
                    break;
                case 4:
                    for (int i = 0; i < arr.length ; i++) {
                        sum += arr[i];
                    }
                    dtb = sum / count;
                    System.out.printf("Điểm trung bình là: %.1f \n",dtb);
                    System.out.println();

                    for (int i = 0; i < arr.length ; i++) {
                        if (arr[i] > max) {
                            max = arr[i];
                        }
                    }
                    System.out.printf("Điểm lớn nhất là là: %.1f \n",max);
                    System.out.println();
                    float minx = arr[0];
                    for (int i = 0; i < arr.length ; i++) {
                        if (arr[i] < minx) {
                            minx = arr[i];
                        }
                    }
                    System.out.printf("Điểm nhỏ nhất là là: %.1f \n",minx);
                    System.out.println();

                    for (int i = 1; i < arr.length ; i++) {
                        if (arr[i] > 5) {
                            tb++;
                        }
                    }

                    System.out.println("Số sinh viên có điểm lớn hơn trung bình: "+tb);

                    break;
                case 5:
                    System.out.println("kết thúc!");
                    System.exit(0);
                default:
                    System.out.println("404");
            }

        } while (true);


    }
}
