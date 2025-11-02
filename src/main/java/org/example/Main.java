package org.example;

public class Main {

    static int fib(int n) {
        if (n == 0) return 1;
        if (n == 1) return 1;
        int f0 = 1;
        int f1 = 1;
        for (int i = 2; i <= n; i++) {
            int f = f0 + f1;
            f0 = f1;
            f1 = f;
        }
        return f1;
    }

    public static void main(String[] args) {
        System.out.println(fib(0));
    }
}