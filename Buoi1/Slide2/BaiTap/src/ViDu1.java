import java.util.Scanner;

public class ViDu1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập a: ");
        int a = sc.nextInt();
        if (a > 0) {
            System.out.println("Căn bậc 2: " + Math.sqrt(a));
        }
        else {
            System.out.println("Số không thỏa mãn!");
        }
    }
}