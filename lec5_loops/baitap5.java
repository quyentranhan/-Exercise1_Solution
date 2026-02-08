package lec5_loops;

import java.util.Scanner;
import java.util.*;

public class baitap5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();
        int random = rd.nextInt(10) + 1;
        int soNhap;
        int dem = 0;
        do {
            System.out.print("nhap mot so tu 1-10: ");
            soNhap = sc.nextInt();
            dem++;
            if (soNhap != random) {
                System.out.println("nhap lai!");
            }
        } while (soNhap != random);
        System.out.println("dung roi");
        System.out.println("so ngau nhien la: " + random);
        System.out.println("ban da nhap " + dem + " lan.");
    }
}
