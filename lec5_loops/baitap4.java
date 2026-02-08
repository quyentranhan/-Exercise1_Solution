package lec5_loops;

import java.util.*;
import java.util.Scanner;

public class baitap4 {

    public static void main(String[] args) {
        Random rd = new Random();
        double n = rd.nextDouble() * (100.0 - 1.0) + 1.0;
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap vao so thuc: ");
        double x = sc.nextDouble();
        if (x == n) {
            System.out.println(x + " = " + n);
        } else if (x < n) {
            System.out.println(x + " < " + n);
        } else {
            System.out.println(x + " > " + n);
        }
    }
}
