package Lec6_ArrayList;

import java.util.ArrayList;

public class bai2_thaydoimau {

    public static void main(String[] args) {
        ArrayList<String> thaydoimau = new ArrayList<>();
        thaydoimau.add("Xanh");
        thaydoimau.add("Do");
        thaydoimau.add("Tim");
        thaydoimau.add("Den");
        thaydoimau.add("Hong");
        thaydoimau.set(1, "Vang");
        System.out.println(thaydoimau);
    }
}
