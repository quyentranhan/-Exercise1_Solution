package Lec6_ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class bai1_hienthisonguyen {

    public static void main(String[] args) {
        ArrayList<Integer> songuyen = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap so luong n: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("nhap n: ");
            int x = sc.nextInt();
            songuyen.add(x);
        }
        for (Integer songuyenn : songuyen) {
            System.out.println("cac phan tu da nhap la: " + songuyenn + " ");
        }
    }
}
