import java.util.Scanner;

public class ViDu2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mức lương của bạn: ");
        double luong = sc.nextInt();
        int thue = 0;
        if(luong < 9000000) {
            System.out.println("Không mất thuế!!!");
        }
        else if(luong >= 9000000 && luong < 15000000) {
            thue = (int)(luong * 0.1);
        }
        else if(luong >= 15000000 && luong < 30000000) {
            thue = (int)(luong * 0.15);
        }
        else {
            thue = (int)(luong * 0.2);
        }

        System.out.println("Thuế thu nhập là " + thue + "VND");
    }
}
