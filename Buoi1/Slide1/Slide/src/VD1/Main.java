package VD1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập a: ");
        int a = sc.nextInt();
        System.out.print("Nhập b: ");
        int b = sc.nextInt();
        int c = a + b;
        System.out.printf("Phép cộng: %d + %d = %d\n", a, b, c);
    }
}
