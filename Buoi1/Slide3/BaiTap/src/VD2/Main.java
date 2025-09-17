package VD2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số phần tử của mảng: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        int sum = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Nhập phần tử arr[" + i + "]: ");
            a[i] = sc.nextInt();
            sum += a[i];
        }

        double tb = (double) sum / n;
        System.out.println("Trung bình cộng của mảng = " + tb);

        for (int i = 0; i < n; i++) {
            System.out.println("Lập phương phần tử " + a[i] + "^3 = " + a[i] * a[i] * a[i]);
        }
    }
}
