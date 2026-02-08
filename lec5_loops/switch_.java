package lec5_loops;
import java.util.Scanner;
public class switch_ {
    public static void main (String[] args ) {
        Scanner sc = new Scanner (System.in);
        System.out.print("nhap n: ");
        int n = sc.nextInt();
        switch(n) {
            case 1:
                System.out.println("mot");
                break;
            case 2:
                System.out.println("hai");
                break;
            case 3:
                System.out.println("ba");
                break;
            case 4:
                System.out.println("bon");
                break;
            case 5:
                System.out.println("nam");
                break;
            default:
                System.out.println("vui long nhap tu 1 den 5: ");
        }
    }
}
