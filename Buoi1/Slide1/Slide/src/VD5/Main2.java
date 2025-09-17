package VD5;

import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập a: ");
        double a = sc.nextDouble();
        System.out.print("Nhập b: ");
        double b = sc.nextDouble();

        System.out.printf("%.2f lũy %.2f là: " + Math.pow(a,b), a, b);
        System.out.println("\nGiá trị nhỏ nhất là: " + Math.min(a,b));
    }
}
