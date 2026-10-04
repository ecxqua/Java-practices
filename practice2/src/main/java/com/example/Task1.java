package com.example;


public class Task1 {

    public static void main(String[] args) {
        printTangentTable();
    }

   public static void printTangentTable() {
        for (int x = 0; x <= 90; x += 5) {
            if (x == 90) {
                System.out.println("tg(" + x + ") = не определён");
            } else {
                
                double radians = Math.toRadians(x);
                
                double y = Math.tan(radians);

                System.out.printf("tg(%d) = %.4f%n", x, y);
            }
        }
    }
}
