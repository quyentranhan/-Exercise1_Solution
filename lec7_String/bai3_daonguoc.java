package lec7_String;

import java.util.*;

public class bai3_daonguoc {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap chuoi: ");
        String chuoi = sc.nextLine();
        String daonguoc = new StringBuilder(chuoi).reverse().toString();
        System.out.println("chuoi sau khi dao nguoc la: " + daonguoc);
    }
}
