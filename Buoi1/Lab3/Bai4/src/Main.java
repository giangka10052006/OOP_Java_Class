
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số sinh viên: ");
        int n = Integer.parseInt(sc.nextLine());

        String[] name = new String[n];
        double[] diem = new double[n];

        for (int i = 0; i < n;i++) {
            System.out.println(">> Sinh viên thứ " + (i + 1) + ": ");
            System.out.print("Nhập tên: ");
            name[i] = sc.nextLine();
            System.out.print("Nhập điểm: ");
            diem[i] = Double.parseDouble(sc.nextLine());
        }

        for(int i = 0; i < n - 1;i++){
            for(int j = i + 1; j < n;j++) {
                if(diem[i] > diem[j]) {
                    double tmp = diem[i];
                    diem[i] = diem[j];
                    diem[j] = tmp;

                    String tmp1 = name[i];
                    name[i] = name[j];
                    name[j] = tmp1;
                }
            }
        }

        System.out.println(">>>Sinh viên điểm tăng dần: ");
        String hocLuc = " ";
        for(int i = 0; i < n;i++) {
            if(diem[i] < 5){
                hocLuc = "Yếu";
            }
            else if(diem[i] >= 5 && diem[i] < 6.5) {
                hocLuc = "Trung Bình";
            }
            else if(diem[i] >= 6.5 && diem[i] < 7.5) {
                hocLuc = "Khá";
            }
            else if(diem[i] >= 7.5 && diem[i] < 9) {
                hocLuc = "Giỏi";
            }
            else {
                hocLuc = "Xuất sắc";
            }
            System.out.println("->Sinh viên thứ " + (i + 1) + ":");
            System.out.println("-Họ tên: " + name[i]);
            System.out.println("-Điểm: " + diem[i]);
            System.out.println("-Học lực: " + hocLuc);
        }
    }
}
