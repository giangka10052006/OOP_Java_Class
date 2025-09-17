package Bai2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập hệ số a: ");
        int a = sc.nextInt();
        System.out.print("Nhập hệ số b: ");
        int b = sc.nextInt();
        System.out.print("Nhập hệ số c: ");
        int c = sc.nextInt();
        if (a == 0) {
            if (b == 0) {
                if (c == 0) {
                    System.out.println("Vô số nghiệm.");
                } else {
                    System.out.println("Vô nghiện.");
                }
            } else {
                double x = (double) -c / b;
                System.out.println("Nghiệm của phương trình là: " + x);
            }
        } else {
            double denta = b * b - 4 * a * c;
            if (denta < 0) {
                System.out.println("Vô nghiệm");
            } else if (denta == 0) {
                double x = (double) -b / (2 * a);
                System.out.println("Nghiệm của phương trình là: " + x);
            }
            else {
                double x1 = (-b + Math.sqrt(denta))/ (2 * a);
                double x2 = (-b - Math.sqrt(denta))/ (2 * a);

                System.out.printf("Phương trình có 2 nghiệm: %.2f và %.2f", x1,x2);
            }
        }
    }
}
