package Lec6_ArrayList;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;

public class bai11_toidavatoithieu {

    public static void main(String[] args) {
        Random rd = new Random();
        ArrayList<Integer> songuyen = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            int x = rd.nextInt(100) + 1;
            System.out.println("So random thu " + (i + 1) + ": " + x);
            songuyen.add(x);
        }
        int max = songuyen.get(0);
        for (int i = 0; i < 10; i++) {
            if (songuyen.get(i) > max) {
                max = songuyen.get(i);
            }
        }
        System.out.println("Maximum la: " + max);
        int min = songuyen.get(0);
        for (int i = 0; i < 10; i++) {
            if (songuyen.get(i) < min) {
                min = songuyen.get(i);
            }
        }
        System.out.println("Minimum la: " + min);
    }
}
