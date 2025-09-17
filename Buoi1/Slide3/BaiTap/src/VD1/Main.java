package VD1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println(">> BẢNG CỬU CHƯƠNG 7 <<");
        for(int i = 1; i <= 10; i++) {
            System.out.println("7 x " + i + " = " + 7 * i);
        }

        int cnt = 0;
        int sum = 0;
        for (int i = 27; i <= 250; i++) {
            if (i % 3 == 0) {
                sum += i;
                cnt++;
            }
        }
        double tb = (double) sum / cnt;
        System.out.println("Trung bình cộng: " + tb);

        // Nhập điểm
        Scanner sc = new Scanner(System.in);
        int diem;
        do {
            System.out.print("Nhập điểm: ");
            diem = sc.nextInt();
        } while(diem >= 0 && diem <= 10);
    }
}
