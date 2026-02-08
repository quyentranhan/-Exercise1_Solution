package lec5_loops;

import java.util.*;

public class baitap3 {

    public static void main(String[] args) {
        Random rd = new Random();
        int num = rd.nextInt(80 - 3 + 1) + 3;
        System.out.println("so ngau nhien la: " + num);
        if (num % 2 == 0) {
            System.out.println("day la so chan");
        } else {
            System.out.println("day la so le");
        }
    }
}
