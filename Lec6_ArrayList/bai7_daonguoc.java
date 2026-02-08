package Lec6_ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class bai7_daonguoc {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> songuyen = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            System.out.print("Nhap so thu " + (i + 1) + ": ");
            int x = sc.nextInt();
            songuyen.add(x);
        }
        int n = 5;
        for (int i = 0; i < n / 2; i++) {
            int temp = songuyen.get(i);
            songuyen.set(i, songuyen.get(n - i - 1));
            songuyen.set(n - i - 1, temp);
        }
        System.out.println(songuyen);
    }
}
