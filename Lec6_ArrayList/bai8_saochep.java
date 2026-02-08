package Lec6_ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class bai8_saochep {

    public static void main(String[] args) {
        ArrayList<String> saochep = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 5; i++) {
            System.out.print("Nhap ten trai cay thu " + (i + 1) + ": ");
            String x = sc.nextLine();
            saochep.add(x);
        }
        ArrayList<String> copy = new ArrayList<>(saochep);
        System.out.println("Mang goc: " + saochep);
        System.out.println("Mang sao chep: " + copy);
    }
}
