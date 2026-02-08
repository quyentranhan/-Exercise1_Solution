package lec5_loops;
import java.util.Scanner;
public class homework {
    public static void main (String[] args ) {
        Scanner sc = new Scanner (System.in);
        System.out.print("nhap a: ");
        int a = sc.nextInt();
        System.out.print("nhap b: ");
        int b = sc.nextInt();
        System.out.print("nhap toan tu ( +, -, *, / ): ");
        char tinhtoan = sc.next().charAt(0);
        switch(tinhtoan) {
            case '+': 
                System.out.println("a + b = " + (a+b));
                break;
            case '-': 
                System.out.println("a - b = " + (a-b));
                break;
            case '*': 
                System.out.println("a * b = " + (a*b));
                break;
            case '/': 
                System.out.println("a / b = " + (a/b));
                break;
            default:
                System.out.println("khong the tinh toan");
        }
    }
}
