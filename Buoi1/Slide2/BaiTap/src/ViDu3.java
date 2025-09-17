import java.util.Scanner;

public class ViDu3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập tháng: ");
        int month = sc.nextInt();
        System.out.print("Nhập năm: ");
        int year = sc.nextInt();
        int day = 0;
        switch (month) {
            case 4:
            case 6:
            case 9:
            case 11:
                day = 30;
                break;
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                day = 31;
                break;
            case 2:
                if(year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
                    day = 29;
                }
                else {
                    day = 28;
                }
                break;
            default:
                System.out.println("Không hợp lệ!!!");
                break;
        }
        if(day != 0) {
            System.out.printf("Tháng %d năm %d có %d ngày.", month, year, day);
        }
    }
}
