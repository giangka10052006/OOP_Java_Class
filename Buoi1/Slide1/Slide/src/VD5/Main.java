package VD5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int b = (int)(Math.random() * (12 - 5 + 1)) + 5;
        System.out.println("Số ngẫu nhiên là: " + b);
        System.out.printf("Căn bậc 2 của %d là " + Math.sqrt(b),b);
    }
}
