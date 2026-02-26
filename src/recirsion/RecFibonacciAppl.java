package recirsion;

import java.util.Arrays;

public class RecFibonacciAppl {

    static void main(String[] args) {

        long start = System.currentTimeMillis();
        System.out.println(fibonacci(45));
        System.out.println("Simple fib - " + (System.currentTimeMillis() - start));
        start = System.currentTimeMillis();
        System.out.println(fibonacciRec(45));
        System.out.println("Rec fib - " + (System.currentTimeMillis() - start));
        start = System.currentTimeMillis();
        System.out.println(fibMemo(45));
        System.out.println("Rec fib - " + (System.currentTimeMillis() - start));

    }

    public static long fibonacci(int n) {

        if (n <= 1)
            return n;

        long n1 = 0;
        long n2 = 1;
        long res = n1 + n2;

        while (n > 2) {

            n1 = n2;
            n2 = res;
            res = n1 + n2;
            n--;

        }
        return res;
    }

    public static long fibonacciRec(int n) {

        if (n <= 1)
            return n;

        return fibonacciRec(n - 1) + fibonacciRec(n - 2);

    }

    public static long fibMemo(int n) {

        long[] memo = new long[n + 1];
        Arrays.fill(memo, -1);
        return fibMemo(n, memo);

    }

    //мемоизация - это сохранение результатов уже вычисленных функций, чтобы не выполнять их повторно
    private static long fibMemo(int n, long[] memo) {
        if (n <= 1)
            return n;
        if (memo[n] != -1)
            return memo[n];
        memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
        return memo[n];
    }

    public static long sumArray(int[] arr) {

        return sumArray(arr, 0);

    }

    private static long sumArray(int[] arr, int i) {

        return i == arr.length ? 0 : arr[i] + sumArray(arr, i+1); //пока не достигаем конца - вызывает сам себя и складывает

    }

}
