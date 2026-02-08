package Lec6_ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class bai5_xoaphantu {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> songuyen = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            System.out.print("Nhap so thu " + (i + 1) + ": ");
            int x = sc.nextInt();
            songuyen.add(x);
        }
        songuyen.remove(3);
        System.out.println(songuyen);
    }
}
