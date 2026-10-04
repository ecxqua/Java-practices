package com.example;

public class Task3 {
    public static void main(String[] args) {
        System.out.println(hasOddDigit(1235));
    }

    public static boolean hasOddDigit(int n) {
            while (n > 0) {
                int digit = n % 10;     
                if (digit % 2 != 0) {   
                    return true;
                }
                n = n / 10;             
            }
            return false;               
        }
}
