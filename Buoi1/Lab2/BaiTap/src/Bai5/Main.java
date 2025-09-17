package Bai5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập điểm: ");
        double diem = sc.nextDouble();
        if (diem >= 8) {
            System.out.println("Xếp loại: Giỏi");
        } else if (diem >= 7) {
            System.out.println("Xếp loại: Khá");
        } else if (diem >= 5) {
            System.out.println("Xếp loại: Trung bình");
        } else {
            System.out.println("Xếp loại: Kém");
        }
    }
}
