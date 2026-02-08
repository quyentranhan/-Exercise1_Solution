package lec5_loops;
import java.util.Scanner;
public class ex_while {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int num = 1;
        while (num <= 200) {
            System.out.print( num + " ");
            num = num*2;
        }
    }
}
