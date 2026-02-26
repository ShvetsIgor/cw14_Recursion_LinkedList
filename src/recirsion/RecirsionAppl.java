package recirsion;

public class RecirsionAppl {

    //f1 (f1() ) либо вызывает сам себя - явная рекурсия
    // вызывает функцию, которая вызывает самого себя - неявная

    //долно быть как минимум два выхода из функции - рекурсивный и нет
    //каждый рекурсивный выход должен приближать нас к нерекурсивному - должен быть шаг (как у цикла)

    static void main(String[] args) {

        //f1(3);
        System.out.println(factorial(5));
        System.out.println(recFactorial(5));
        System.out.println(recFactorial1(5));

    }

    public static void f1(int x) {

        if (x > 5){
            System.out.println("x in return = " + x);
            return; //нерекурсивный выход
        }
        System.out.println("x in body = " + x);
        f1(x+1); // -> тот самый шаг, который приближает нас к выходу по нерекурсивному

    }


    public static int factorial(int n) {

        int res = 1;

        for (int i = 1; i <= n; i++) {
            res *= i;
        }
        return res;
    }

    public static int recFactorial(int n) {

        return n == 0 ? 1 : n * recFactorial(n-1);

    }
    // рекурсия - это когда функция вызывает сама себя
    public static int recFactorial1(int n) {

        if (n == 0)
            return 1;

        System.out.println(" n = " + n);
        int res = n * recFactorial1(n-1);
        System.out.println(res);
        return res;

    }

}
