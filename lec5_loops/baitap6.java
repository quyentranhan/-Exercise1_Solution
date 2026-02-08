package lec5_loops;

import java.util.Scanner;
import java.util.*;

public class baitap6 {

    public static void main(String[] args) {
        Random rd = new Random();
        int n = rd.nextInt(100) + 1;
        Scanner sc = new Scanner(System.in);
        int x;
        do {
            System.out.println("nhap so doan: ");
            x = sc.nextInt();
            if (x > n) {
                System.out.println("nho hon!");
            } else if (x < n) {
                System.out.println("lon hon!");
            } else {
                System.out.println("chuc mung!");
            }
        } while (x != n);
    }
}
