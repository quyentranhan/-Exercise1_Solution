package Lec6_ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class bai10_xoabansao {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> ten = new ArrayList<>();
        ten.add("Thoa");
        ten.add("Diem");
        ten.add("Mo");
        ten.add("No");
        System.out.print("Nhap so luong ten muon them: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap ten: ");
            String x = sc.next();
            ten.add(x);
        }
        for (int i = 0; i < ten.size(); i++) {
            for (int j = ten.size() - 1; j > i; j--) {
                if (ten.get(i).equals(ten.get(j))) {
                    ten.remove(j);
                }
            }
        }
        System.out.println(ten);
    }
}
