package Lec6_ArrayList;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;

public class bai6_solevasochan {

    public static void main(String[] args) {
        Random rd = new Random();
        ArrayList<Integer> songuyen = new ArrayList<>();
        for (int i = 0; i < 15; i++) {
            int x = rd.nextInt(50) + 1;
            System.out.println("So thu " + (i + 1) + " la: " + x);
            songuyen.add(x);
        }
        int soChan = 0;
        int soLe = 0;
        for (int i = 0; i < 15; i++) {
            if (songuyen.get(i) % 2 == 0) {
                soChan++;
            } else {
                soLe++;
            }
        }
        System.out.println("Co " + soChan + " so chan va " + soLe + " so le");
    }
}
