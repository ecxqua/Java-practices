package com.example;

public class task4 
{
    public static void printCorners(int[][] a) {
        if (a == null || a.length == 0) {
            return;
        }

        int m = a.length;

        for (int k = 0; k < m; k++) {
            // Столбец k сверху вниз до строки (m - 1 - k)
            for (int row = 0; row <= m - 1 - k; row++) {
                System.out.print(a[row][k] + " ");
            }

            // Строка (m - 1 - k) слева направо от столбца (k + 1) до конца
            for (int col = k + 1; col < m; col++) {
                System.out.print(a[m - 1 - k][col] + " ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[][] a = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        printCorners(a);
    }
}
