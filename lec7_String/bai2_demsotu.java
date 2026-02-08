package lec7_String;

import java.util.*;

public class bai2_demsotu {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap tu: ");
        String tu = sc.nextLine();
        int dem = 0;
        for (int i = 0; i < tu.length(); i++) {
            if (tu.charAt(i) != ' ' && (i == 0 || tu.charAt(i - 1) == ' ')) {
                dem++;
            }
        }
        System.out.println("so tu trong mang la: " + dem);
    }
}
