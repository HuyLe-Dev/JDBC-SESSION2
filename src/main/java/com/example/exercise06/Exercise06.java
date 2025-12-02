package com.example.exercise06;

import java.util.Scanner;

public class Exercise06 {
    public static void main(String[] args) {
    // Viết chương trình Java để tính tổng các 
    // chữ số của một số nguyên bất kỳ được nhập từ bàn phím.
    // Ví dụ: với số 12345, tổng các chữ số là: 1+2+3+4+5=15.

    //         Đầu vào:
    // Một số nguyên N, có thể âm hoặc dương, được nhập từ bàn phím.
    // Xử lý:
    // Nếu số là âm, chuyển nó thành số dương.
    // Sử dụng vòng lặp để tách từng chữ số của N (lấy phần dư khi chia 10).
    // Cộng các chữ số lại để tính tổng.
    // In ra tổng của các chữ số.
    // Đầu ra:
    // Hiển thị tổng các chữ số của N.
    Scanner scanner = new Scanner(System.in);
    long number;
    int sum = 0;
    System.out.print("Nhập một số nguyên bất kỳ: ");
    number = scanner.nextLong();
    number = Math.abs(number); // Chuyển số âm thành dương nếu cần
    while (number != 0) {
        sum += number % 10; // Lấy chữ số cuối cùng và cộng vào tổng
        number /= 10; // Loại bỏ chữ số cuối cùng

    }

    System.out.println("Tổng các chữ số là: " + sum);
}    
}
