package com.example;

public class task2 
{
    public static void countDecreasingSegments(int[] a) {
        if (a == null || a.length < 2) {
            System.out.println(0);
            return;
        }

        int count = 0;
        int i = 0;

        while (i < a.length - 1) {
            if (a[i] > a[i + 1]) {
                count++;
                while (i < a.length - 1 && a[i] > a[i + 1]) {
                    i++;
                }
            } else {
                i++;
            }
        }

        System.out.println(count);
    }

    public static void main(String[] args) {
        int[] a = {5, 4, 3, 2, 6, 5, 4, 7, 1};
        countDecreasingSegments(a);
    }
}
