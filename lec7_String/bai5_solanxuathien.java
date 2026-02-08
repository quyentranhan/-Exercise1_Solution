package lec7_String;

import java.util.*;

public class bai5_solanxuathien {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap chuoi: ");
        String chuoi = sc.nextLine();
        System.out.print("nhap ky tu muon dem: ");
        char a = sc.next().charAt(0);
        int dem = 0;
        for (int i = 0; i < chuoi.length(); i++) {
            if (chuoi.charAt(i) == a) {
                dem++;
            }
        }
        System.out.println("so lan xuat hien la: " + dem);
    }
}
