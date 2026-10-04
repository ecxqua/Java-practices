package com.example;

public class Task2 {
        public static void main(String[] args) {
        degreeN(2, 3);
    }

    public static void degreeN(double A, int N){
        for (double i=1; i<=N; i++){
            System.out.println(Math.pow(A, i));
        }
    }
}
