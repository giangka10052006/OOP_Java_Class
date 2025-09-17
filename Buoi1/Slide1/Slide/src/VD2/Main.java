package VD2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập điểm môn a: ");
        double a = sc.nextDouble();
        System.out.print("Nhập điểm môn b: ");
        double b = sc.nextDouble();
        System.out.print("Nhập điểm môn c: ");
        double c = sc.nextDouble();

        double medium = (a + b + c) / 4;
        System.out.printf("Trung bình điểm các môn: %.2f", medium);
    }
}
