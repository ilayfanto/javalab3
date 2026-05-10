package org.example.task3;


public class FactorialCalc {

    /**
     * Произведение всех чётных чисел от 2 до n включительно.
     * Если n нечётное — берём ближайшее меньшее чётное.
     */
    public long evenFactorial(int n) {
        if (n < 2) return 1; // 0!! = 1 по соглашению

        long result = 1;
        // Идём по чётным: 2, 4, 6, ..., n
        for (int i = 2; i <= n; i += 2) {
            result *= i;
        }
        return result;
    }


    public long oddFactorial(int n) {
        if (n < 1) return 1;

        long result = 1;
        // Идём по нечётным: 1, 3, 5, ..., n
        for (int i = 1; i <= n; i += 2) {
            result *= i;
        }
        return result;
    }
}