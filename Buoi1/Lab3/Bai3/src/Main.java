import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số phần tử của mảng: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i = 0; i < n;i++){
            System.out.print("a[" + (i + 1) + "] = ");
            a[i] = sc.nextInt();
        }

        Arrays.sort(a);
        int cnt = 0, sum = 0;
        System.out.println("Sau khi sắp xếp:");
        for(int i = 0; i < n;i++){
            System.out.print(a[i] + " ");
            if(a[i] % 3 == 0) {
                sum += a[i];
                cnt++;
            }
        }
        System.out.println("\nGiá trị nhỏ nhất là: " + a[0]);
        System.out.println("Trung bình cộng phần tử chia hết cho 3: " + (double) sum / cnt);
    }
}