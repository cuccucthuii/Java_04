package HomeWork;

import java.util.Scanner;

public class xuatsac2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so luong nhan vien: ");
        int n = Integer.parseInt(sc.nextLine());
        float[] salary = new float[n];
        boolean isSort = false;
        int count = 0;
        for (int i = 0; i < salary.length; i++) {
            System.out.printf("Nhap luong cho nhan vien thu %d: ", i);
            salary[i] = Float.parseFloat(sc.nextLine());
            count++;
        }
        float sum_salary = 0;
        float tb = 0;
        float max_salary = salary[0];
        float min_salary = salary[0];
        int ltb = 0;

        do {
            System.out.println("--- QUAN LY LUONG NHAN VIEN ---");
            System.out.println("1. Xem danh sach luong");
            System.out.println("2. Sap xep luong");
            System.out.println("3. Tim kiem luong cu the");
            System.out.println("4. Thong ke luong");
            System.out.println("5. Thoat");
            System.out.print("Lua chon cua ban: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Xem danh sach luong");
                    for (int i = 0; i < salary.length; i++) {
                        System.out.printf("%.2f ", salary[i]);
                    }
                    System.out.println();
                    break;
                case 2:
                    System.out.println("1.Tang dan");
                    System.out.println("2.Giam dan");
                    int choice2 = Integer.parseInt(sc.nextLine());
                    switch (choice2) {
                        case 1:
                            System.out.println("Tang dan");
                            for (int i = 0; i < salary.length; i++) {
                                for (int j = 0; j < salary.length - i - 1; j++) {
                                    if (salary[j] > salary[j + 1]) {
                                        float tmp = salary[j];
                                        salary[j] = salary[j + 1];
                                        salary[j + 1] = tmp;
                                    }
                                }
                            }
                            for (int i = 0; i < salary.length; i++) {
                                System.out.printf("%.2f ", salary[i]);
                            }
                            System.out.println();
                            isSort = true;
                            break;
                        case 2:
                            System.out.println("Giam dan");
                            for (int i = 0; i < salary.length; i++) {
                                for (int j = 0; j < salary.length - i - 1; j++) {
                                    if (salary[j] < salary[j + 1]) {
                                        float tmp = salary[j];
                                        salary[j] = salary[j + 1];
                                        salary[j + 1] = tmp;
                                    }
                                }
                            }
                            for (int i = 0; i < salary.length; i++) {
                                System.out.printf("%.2f ", salary[i]);
                            }
                            System.out.println();
                            isSort = true;
                            break;
                        default:
                            System.out.println("Vui long nhap 1-2");
                    }
                    break;

                case 3:
                    System.out.println("Tim kiem luong cu the");
                    float findSalary;
                    System.out.println("Nhap so luong can tim: ");
                    findSalary = Float.parseFloat(sc.nextLine());
                    boolean isFound = false;

                    if (isSort == true) {
                        int left = 0;
                        int right = salary.length - 1;
                        int mid;
                        do {
                            mid = (left + right) / 2;
                            if (salary[mid] > findSalary) {
                                right = mid - 1;
                            }
                            if (salary[mid] < findSalary) {
                                left = mid + 1;
                            }
                            isFound = true;
                        } while (salary[mid] != findSalary && left <= right);
                        if (findSalary == salary[mid]) {
                            System.out.printf("Luong cua nguoi co id la %d co luong %.2f", mid, findSalary);
                        }
                        isFound = true;
                    } else {
                        for (int i = 0; i < salary.length; i++) {
                            if (findSalary == salary[i]) {
                                System.out.printf("Luong cua nguoi co id la %d co luong %.2f\n", i, findSalary);
                                isFound = true;
                            }
                        }
                    }
                    if (!isFound) {
                        System.out.println("Khong tim thay luong");
                    }
                    break;
                case 4:
                    for (int i = 0; i < salary.length; i++) {
                        sum_salary += salary[i];
                    }
                    System.out.printf("Tổng lương: %.1f", sum_salary);
                    System.out.println();

                    System.out.printf("Lương trung bình: %.1f",sum_salary / count);
                    System.out.println();

                    for (int i = 0; i < salary.length; i++) {
                        if (salary[i] > max_salary) {
                            max_salary = salary[i];
                        }
                    }
                    System.out.printf("Lương cao nhất: %.1f", max_salary);
                    System.out.println();

                    for (int i = 0; i < salary.length; i++) {
                        if (salary[i] < min_salary) {
                            min_salary = salary[i];
                        }
                    }
                    System.out.printf("Lương thấp nhất: %.1f", min_salary);
                    System.out.println();

                    for (int i = 0; i < salary.length; i++) {
                        if (salary[i] > 7000) {
                            ltb++;
                        }
                    }
                    System.out.println("Số người có lương lớn hơn trung bình: "+ltb);
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("Vui long nhap 1-5");
            }
        } while (true);
    }
}
