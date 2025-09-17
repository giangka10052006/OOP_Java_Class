package Bai1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập hệ số a: ");
        int a = sc.nextInt();
        System.out.print("Nhập hệ số b: ");
        int b = sc.nextInt();

        if (a == 0) {
            if (b == 0) {
                System.out.println("Vô số nghiệm.");
            } else {
                System.out.println("Vô nghiện.");
            }
        } else {
            double x = (double)-b / a;
            System.out.println("Nghiệm của phương trình là: " + x);
        }
    }
}