import java.util.Scanner;

public class Bai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap canh cua khoi lap phuong: ");
        int a = sc.nextInt();
        int theTich = a * a * a;
        System.out.println("Thể tích khối lập phương là: " + theTich);
    }
}
