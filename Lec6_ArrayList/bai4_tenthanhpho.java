package Lec6_ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class bai4_tenthanhpho {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> thanhpho = new ArrayList<>();
        System.out.print("Nhap so luong thanh pho: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap ten thanh pho " + (i + 1) + ": ");
            String x = sc.nextLine();
            thanhpho.add(x);
        }
        for (int i = 0; i < n; i++) {
            if (thanhpho.get(i).contains("London")) {
                System.out.println(thanhpho.get(i));
            }
        }
    }
}
