import java.sql.SQLOutput;
import java.util.Scanner;

public class ViDu4 {

    public static void add() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập a: ");
        int a = sc.nextInt();
        System.out.print("Nhập b: ");
        int b = sc.nextInt();
        int c = a + b;
        System.out.println("Kết quả: " + c);
    }

    public static void sub() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập a: ");
        int a = sc.nextInt();
        System.out.print("Nhập b: ");
        int b = sc.nextInt();
        int c = a - b;
        System.out.println("Kết quả: " + c);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int chon;
        do {
            System.out.println(">> MÁY TÍNH CÁ NHÂN <<");
            System.out.println("+--------------------+");
            System.out.println("| 1.Cộng             |");
            System.out.println("| 2.Trừ              |");
            System.out.println("| 3.Kết Thúc         |");
            System.out.println("+--------------------+");
            System.out.print(">>> Chọn chức năng: ");
            chon = sc.nextInt();
            switch (chon) {
                case 1:
                    add();
                    break;
                case 2:
                    sub();
                    break;
                default:
                    System.out.println(">> KẾT THÚC <<");
            }
        }
        while (chon != 3);
    }
}
