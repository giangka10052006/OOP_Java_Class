package VD3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] student = new String[5];
        for (int i = 0; i < 5;i++) {
            System.out.print("Nhập tên sinh viên thứ " + i + ": " );
            student[i] = sc.nextLine();
        }

        Arrays.sort(student);

        System.out.println("\nDanh sách sinh viên sau khi sắp xếp tăng dần:");
        for (String ten : student) {
            System.out.println(ten);
        }
    }
}
