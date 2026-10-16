package com.example;

public class task3 
{
    public static int[] createArrayB(int[] a) {
        if (a == null) {
            return new int[0];
        }

        int[] b = new int[a.length];
        int sum = 0;

        for (int i = a.length - 1; i >= 0; i--) {
            sum += a[i];
            b[i] = sum;
        }

        for (int i = 0; i < b.length; i++) {
            System.out.print(b[i] + " ");
        }
        System.out.println();

        return b;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        createArrayB(a);
    }
}
