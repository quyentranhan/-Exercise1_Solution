package lec5_loops;
public class while_loop {
    public static void main (String[] args ) {
        int n = 91;
        int factor = 2;
        while ( n % factor != 0 ) {
            factor++;
        }
        System.out.println("First factor is " +factor);
    }
}
