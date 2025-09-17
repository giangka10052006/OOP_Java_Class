package Bai4;

import java.util.Scanner;

public class Main {
    public static void giaiPTB1() {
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
            double x = (double) -b / a;
            System.out.println("Nghiệm của phương trình là: " + x);
        }
    }

    public static void giaiPTB2() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập hệ số a: ");
        int a = sc.nextInt();
        System.out.print("Nhập hệ số b: ");
        int b = sc.nextInt();
        System.out.print("Nhập hệ số c: ");
        int c = sc.nextInt();
        if (a == 0) {
            if (b == 0) {
                if (c == 0) {
                    System.out.println("Vô số nghiệm.");
                } else {
                    System.out.println("Vô nghiện.");
                }
            } else {
                double x = (double) -c / b;
                System.out.println("Nghiệm của phương trình là: " + x);
            }
        } else {
            double denta = b * b - 4 * a * c;
            if (denta < 0) {
                System.out.println("Vô nghiệm");
            } else if (denta == 0) {
                double x = (double) -b / (2 * a);
                System.out.println("Nghiệm của phương trình là: " + x);
            }
            else {
                double x1 = (-b + Math.sqrt(denta))/ (2 * a);
                double x2 = (-b - Math.sqrt(denta))/ (2 * a);

                System.out.printf("Phương trình có 2 nghiệm: %.2f và %.2f", x1,x2);
            }
        }
    }

    public static void tinhTienDien() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số điện sử dụng trong tháng: ");
        int soDien = sc.nextInt();

        int tien;

        if (soDien <= 50) {
            tien = soDien * 1000;
        } else {
            tien = 50 * 1000 + (soDien - 50) * 1200;
        }

        System.out.println("Số tiền điện phải trả là: " + tien + " VNĐ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int chon;
        do {
            System.out.println("+----------------------------+");
            System.out.println("|1.Giải phương trình bậc nhất|");
            System.out.println("|2.Giải phương trình bậc 2   |");
            System.out.println("|3.Tính tiền điện            |");
            System.out.println("|4.Kết thúc                  |");
            System.out.println("+----------------------------+");
            System.out.print(">> Chọn chức năng: ");
            chon = sc.nextInt();
            switch (chon) {
                case 1:
                    giaiPTB1();
                    break;
                case 2:
                    giaiPTB2();
                    break;
                case 3:
                    tinhTienDien();
                    break;
                case 4:
                    System.out.println(">> Kết Thúc <<");
                    break;
                default:
                    System.out.println("Không hợp lệ");
            }
        } while (chon != 4);
    }
}
