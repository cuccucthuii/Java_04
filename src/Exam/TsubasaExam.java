package Exam;

import java.util.Scanner;

public class TsubasaExam {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        int n;
        System.out.print("Nhap so luong sinh vien: ");
        n = Integer.parseInt(sc.nextLine());
        int[] points = new int[n];
        int dtb;
        int pass = 0;
        int miss = 0;
        int rank = 0;
        int cnt = 0;
        do {
            System.out.println("***** MENU *****");
            System.out.println("1. Nhập danh sách điểm sinh viên");
            System.out.println("2. In danh sách điểm");
            System.out.println("3. Tính điểm trung bình của các sinh viên");
            System.out.println("4. Tìm điểm cao nhất và thấp nhất");
            System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
            System.out.println("6. Sắp xếp điểm tăng dần");
            System.out.println("7. Thống kê số lượng sinh viên giỏi và xuất sắc");
            System.out.println("8. Thoát");
            System.out.println("****************");
            System.out.println("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    points = new int[n];

                    for (int i = 0; i < n; i++) {
                        System.out.printf("Nhap diem thu [%d] = ", i + 1);
                        points[i] = Integer.parseInt(sc.nextLine());
                    }
                    cnt++;
                    break;
                case 2:
                    if (cnt == 0) {
                        System.out.println("Chua co du lieu diem.");
                    } else {
                        System.out.println("In danh sach diem sinh vien");
                        for (int i = 0; i < points.length; i++) {
                            System.out.println("Diem thu [" + i + "] = " + points[i]);
                        }
                    }
                    break;
                case 3:
                    if (cnt == 0) {
                        System.out.println("Chua co du lieu diem.");
                    }else {
                        int sum = 0;
                        System.out.println("Diem trung binh cua sinh vien");
                        for (int point : points) {
                            sum += point;
                        }
                        dtb = sum / points.length;
                        System.out.printf("Diem trung binh cua sinh vien la: %d \n", dtb);
                    }
                    break;
                case 4:
                    int min = points[0];
                    int max = points[0];
                    for (int i = 0; i < points.length; i++) {
                        if (points[i] > max) {
                            max = points[i];
                        }
                        if (points[i] < min) {
                            min = points[i];
                        }
                    }
                    System.out.println("Max: " + max);
                    System.out.println("Min: " + min);
                    break;
                case 5:
                    for (int i = 0; i < points.length; i++) {
                        if (points[i] >= 5) {
                            pass++;
                        }
                        if (points[i] < 5) {
                            miss++;
                        }
                    }
                    System.out.println("Pass: " + pass);
                    System.out.println("Miss: " + miss);
                    break;
                case 6:
                    for (int i = 0; i < points.length - 1; i++) {
                        for (int j = i + 1; j < points.length; j++) {
                            if (points[i] > points[j]) {
                                int temp = points[i];
                                points[i] = points[j];
                                points[j] = temp;
                            }
                        }
                    }
                    System.out.println("Diem sau khi sap xep");
                    for (int point : points) {
                        System.out.println(point + " ");
                    }
                    break;
                case 7:
                    for (int i = 0; i < points.length; i++) {
                        if (points[i] >= 8) {
                            rank++;
                        }
                    }
                    System.out.println("Số lượng sinh viên giỏi và suất xắc là: " + rank);
                    break;
                case 8:
                    System.exit(0);
                default:
            }

        } while (true);
    }
}
