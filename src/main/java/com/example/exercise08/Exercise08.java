package com.example.exercise08;

import java.util.Scanner;

public class Exercise08 {
    public static void main(String[] args) {
        // Nhập vào một số hợp lệ(100-999):
        // Nhập vào một số 100-999
        // Nếu người dùng nhập vào số vượt ngoài phạm vi 100-999 thì thông báo “Số nhập vào không hợp lệ”
        // Tách số:
        // Tách một số có 3 chữ số thành 3 số có một chữ số và lưu chúng vào các biến hundreds, tens, units.
        // In ra kết quả tương ứng:
        // Sử dụng switch-case hoặc if-else để in ra từng trường hợp tương ứng với từng giá trị hundreds, tens, units. 
        // Ví dụ: khi người dùng nhập vào 123 thì chương trình in ra “Một trăm hai mươi ba”

        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập một số nguyên từ 100 đến 999: ");
        int number = scanner.nextInt();
        if (number < 100 || number > 999) {
            System.out.println("Số nhập vào không hợp lệ");
            return;
        }
        if (number == 100) {
            System.out.println("Một trăm");
            return;
        }
        int hundreds = number / 100;
        int tens = (number / 10) % 10;
        int units = number % 10;
        String hundredsText = "";
        String tensText = "";
        String unitsText = "";
        switch (hundreds) {
            case 1:
                hundredsText = "Một trăm";
                break;
            case 2:
                hundredsText = "Hai trăm";
                break;
            case 3:
                hundredsText = "Ba trăm";
                break;
            case 4:
                hundredsText = "Bốn trăm";
                break;
            case 5:
                hundredsText = "Năm trăm";
                break;
            case 6:
                hundredsText = "Sáu trăm";
                break;
            case 7:
                hundredsText = "Bảy trăm";
                break;
            case 8:
                hundredsText = "Tám trăm";
                break;
            case 9:
                hundredsText = "Chín trăm";
                break;
        }
        switch (tens) {
            case 0:
                tensText = "lẻ";
                break;
            case 1:
                tensText = "mười";
                break;
            case 2:
                tensText = "hai mươi";
                break;
            case 3:
                tensText = "ba mươi";
                break;
            case 4:
                tensText = "bốn mươi";
                break;
            case 5:
                tensText = "năm mươi";
                break;
            case 6:
                tensText = "sáu mươi";
                break;
            case 7:
                tensText = "bảy mươi";
                break;
            case 8:
                tensText = "tám mươi";
                break;
            case 9:
                tensText = "chín mươi";
                break;
        }
        switch (units) {
            case 0:
                unitsText = "";
                break;
            case 1:
                unitsText = "một";
                break;
            case 2:
                unitsText = "hai";
                break;
            case 3:
                unitsText = "ba";
                break;
            case 4:
                unitsText = "bốn";
                break;
            case 5:
                unitsText = "năm";
                break;
            case 6:
                unitsText = "sáu";
                break;
            case 7:
                unitsText = "bảy";
                break;
            case 8:
                unitsText = "tám";
                break;
            case 9:
                unitsText = "chín";
                break;
        }
        System.out.print(hundredsText + " " + tensText);
        if (units != 0) {
            System.out.print(" " + unitsText);
        }

    }
}
