package BT_Assigment;

import java.util.Random;

public class BT2 {
    public static void main(String[] args) {
        Random rd = new Random();
        double so = 1.8 + rd.nextDouble() * (8.0 - 1.8);
        System.out.println("So thuc ngau nhien: " + so);
    }
}
