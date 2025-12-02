package com.example.exercise07;

import java.util.Scanner;

public class Exercise07 {
    public static void main(String[] args) {
//         Viết chương trình Java thực hiện các chức năng sau:

// Nhập ba số nguyên dương từ người dùng, tương ứng với ba cạnh của một tam giác
// Kiểm tra xem ba cạnh nhập vào có tạo thành một tam giác hợp lệ không
// Quy tắc kiểm tra tam giác: Tổng hai cạnh bất kỳ phải lớn hơn cạnh còn lại
// Nếu không hợp lệ, hiển thị thông báo: "Ba cạnh không tạo thành tam giác.”
// Nếu ba cạnh hợp lệ:
// Phân loại tam giác:
// Tam giác đều: Ba cạnh bằng nhau.
// Tam giác cân: Hai cạnh bằng nhau
// Tam giác vuông: Bình phương một cạnh bằng tổng bình phương hai cạnh còn lại
// Tam giác thường: Không thuộc các loại trên
// Hiển thị thông tin chi tiết về loại tam giác
Scanner scanner = new Scanner(System.in);

        int a, b, c;
        System.out.print("Nhập cạnh thứ nhất: ");
        a = scanner.nextInt();
        System.out.print("Nhập cạnh thứ hai: ");
        b = scanner.nextInt();
        System.out.print("Nhập cạnh thứ ba: ");
        c = scanner.nextInt();

        if (a + b > c && a + c > b && b + c > a) {
            if (a == b && b == c) {
                System.out.println("Tam giác đều");
            } else if (a == b || b == c || a == c) {
                System.out.println("Tam giác cân");
            } else if (a * a + b * b == c * c || a * a + c * c == b * b || b * b + c * c == a * a) {
                System.out.println("Tam giác vuông");
            } else {
                System.out.println("Tam giác thường");
            }
        } else {
            System.out.println("Ba cạnh không tạo thành tam giác.");
        }
    }
}
