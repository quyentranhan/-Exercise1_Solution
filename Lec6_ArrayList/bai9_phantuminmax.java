package Lec6_ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class bai9_phantuminmax {

    public static void main(String[] args) {
        ArrayList<Integer> songuyen = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so luong n (>=5): ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap so nguyen n " + (i + 1) + ": ");
            int x = sc.nextInt();
            songuyen.add(x);
        }
        int max = songuyen.get(0);
        for (int i = 0; i < n; i++) {
            if (songuyen.get(i) > max) {
                max = songuyen.get(i);
            }
        }
        System.out.println("Phan tu lon nhat la: " + max);
        int min = songuyen.get(0);
        for (int i = 0; i < n; i++) {
            if (songuyen.get(i) < min) {
                min = songuyen.get(i);
            }
        }
        System.out.println("Phan tu nho nhat la: " + min);
    }
}
