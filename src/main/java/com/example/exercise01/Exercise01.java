package com.example.exercise01;

import java.util.Scanner;

public class Exercise01 {
    public static void main(String[] args) {
        // Nhập một số nguyên từ bàn phím.
        // Sử dụng câu lệnh if-else để xác định số đó là chẵn hay lẻ.
        // Trường hợp số là 0, hiển thị thông báo: "Số không phải chẵn cũng không phải lẻ".
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập một số nguyên: ");
        int number = scanner.nextInt();

        if (number == 0) {
            System.out.println("Số không phải chẵn cũng không phải lẻ");
        } else if (number % 2 == 0) {
            System.out.println("Số " + number + " là số chẵn");
        } else {
            System.out.println("Số " + number + " là số lẻ");
        }

        scanner.close();
    }
}
