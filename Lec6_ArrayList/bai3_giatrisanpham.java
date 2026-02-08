package Lec6_ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class bai3_giatrisanpham {

    public static void main(String[] args) {
        ArrayList<Double> giatri = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so luong san pham: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap gia san pham " + (i + 1) + ": ");
            double x = sc.nextDouble();
            giatri.add(x);
        }
        System.out.print("Gia tung san pham la : ");
        for (Double gtsp : giatri) {
            System.out.print(giatri + " ");
        }
    }
}
