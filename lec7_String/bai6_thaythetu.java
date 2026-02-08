package lec7_String;

import java.util.*;

public class bai6_thaythetu {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap chuoi: ");
        String chuoi = sc.nextLine();
        System.out.print("nhap tu can thay the: ");
        String tucu = sc.nextLine();
        System.out.print("nhap tu moi muon thay the: ");
        String tumoi = sc.nextLine();
        String ketqua = chuoi.replace(tucu, tumoi);
        System.out.println("chuoi sau khi thay the: " + ketqua);

    }
}
