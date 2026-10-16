package com.example;

public class task1 
{
    public static void getAlternatingOrder(int[] a) {
        if (a == null) {
            return;
        }

        int[] result = new int[a.length];
        int left = 0;
        int right = a.length - 1;
        int idx = 0;

        while (left <= right) {
            result[idx++] = a[left];
            if (left != right) {
                result[idx++] = a[right];
            }
            left++;
            right--;
        }

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        getAlternatingOrder(a);
    }
}
