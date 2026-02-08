package Lec6_ArrayList;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;

public class bai12_tongcacsorandom {

    public static void main(String[] args) {
        Random rd = new Random();
        ArrayList<Integer> songuyen = new ArrayList<>();
        int tong = 0;
        for (int i = 0; i < 10; i++) {
            int x = rd.nextInt(100) + 1;
            System.out.println("So random thu " + (i + 1) + ": " + x);
            songuyen.add(x);
            tong += x;
        }
        System.out.println(songuyen);
        System.out.println("Sum of Random Numbers is " + tong);
    }
}
