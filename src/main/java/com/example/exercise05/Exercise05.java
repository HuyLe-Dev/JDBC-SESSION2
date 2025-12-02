package com.example.exercise05;

import java.util.Scanner;

public class Exercise05 {
    public static void main(String[] args) {
    // Sinh viên cần viết một chương trình Java thực hiện các nhiệm vụ sau:
    // Yêu cầu người dùng nhập một số nguyên từ 1 đến 12 (tương ứng với tháng)
    // Sử dụng cấu trúc switch-case để:
    // Hiển thị tên tháng
    // Hiển thị số ngày của tháng:
    // Tháng 1, 3, 5, 7, 8, 10, 12: có 31 ngày
    // Tháng 4, 6, 9, 11: có 30 ngày
    // Tháng 2: có 28 hoặc 29 ngày
    // Xử lý trường hợp người dùng nhập số không hợp lệ (không nằm trong 
    // khoảng 1-12) và hiển thị thông báo: "Tháng không hợp lệ.”

        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập một số nguyên từ 1 đến 12: ");
        int month = scanner.nextInt();
        String monthName;
        int days;
        switch (month) {
            case 1:
                monthName = "Tháng 1";
                days = 31;
                break;
            case 2:
                monthName = "Tháng 2";
                days = 28; // Hoặc 29 ngày trong năm nhuận
                break;
            case 3:
                monthName = "Tháng 3";
                days = 31;
                break;
            case 4:
                monthName = "Tháng 4";
                days = 30;
                break;
            case 5:
                monthName = "Tháng 5";
                days = 31;
                break;
            case 6:
                monthName = "Tháng 6";
                days = 30;
                break;
            case 7:
                monthName = "Tháng 7";
                days = 31;
                break;
            case 8:
                monthName = "Tháng 8";
                days = 31;
                break;
            case 9:
                monthName = "Tháng 9";
                days = 30;
                break;
            case 10:
                monthName = "Tháng 10";
                days = 31;
                break;
            case 11:
                monthName = "Tháng 11";
                days = 30;
                break;
            case 12:
                monthName = "Tháng 12";
                days = 31;
                break;
            default:
                System.out.println("Tháng không hợp lệ.");
                scanner.close();
                return;
        }
        System.out.println(monthName + " có " + days + " ngày.");
        scanner.close();
    }
}
