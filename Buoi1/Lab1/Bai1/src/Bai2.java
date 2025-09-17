import java.util.Scanner;

public class Bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập chiều dài: ");
        double a = sc.nextDouble();
        System.out.print("Nhập chiều rộng: ");
        double b = sc.nextDouble();

        double chuVi = (a + b) * 2;
        double dienTich = a * b;
        double canhNhoNhat = Math.min(a,b);

        System.out.println("Chu vi hình chữ nhật là: " + chuVi);
        System.out.println("Diện tích hình chữ nhật là: " + dienTich);
        System.out.println("Cạnh nhỏ nhất của hình chữ nhật là: " + canhNhoNhat);
    }
}
