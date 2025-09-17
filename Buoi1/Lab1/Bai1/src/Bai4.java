import java.util.Scanner;

public class Bai4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập hệ số a: ");
        int a = sc.nextInt();
        System.out.print("Nhập hệ số b: ");
        int b = sc.nextInt();
        System.out.print("Nhập hệ số c: ");
        int c = sc.nextInt();
        double denta = Math.pow(b,2) - 4 * a * c;
        System.out.println("Căn denta là: " + Math.sqrt(denta));
    }
}
