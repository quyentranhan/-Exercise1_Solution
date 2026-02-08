package lec7_String;

import java.util.*;

public class bai4_bokhoangtrang {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap chuoi: ");
        String chuoi = sc.nextLine();
        String result = "";
        boolean space = false;
        for (int i = 0; i < chuoi.length(); i++) {
            char a = chuoi.charAt(i);
            if (a != ' ') {
                result += a;
                space = false;
            } else {
                if (!space) {
                    result += ' ';
                    space = false;
                }
            }
        }
        result = result.trim();
        System.out.println(result);
    }
}
