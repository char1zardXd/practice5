package com.algoritmation.pykal.practice5.task2;

import java.lang.Math;
import java.util.Scanner;
import java.util.Random;

public class MAIN {
    public static void main(String[] args) {
        // variant 1

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Введить значеня a: ");
        double a = scanner.nextDouble();

        System.out.println("Введіть значення b: ");
        double b = scanner.nextDouble();

        System.out.println("Бажаєте випадкове значення x? (True/False): ");
        boolean choice = scanner.nextBoolean();

        int x;

        if (choice) {
            x = random.nextInt(20);
            System.out.println("x = " + x);
        } else {
            System.out.println("Введіть ваше число x: ");
            x = scanner.nextInt();
        }

        // func(x)
        double f;

        if (x > -2 && x < 10) {
            f = Math.sqrt(b * x + 3);
        } else if (x == 10) {
            f = Math.abs(Math.pow(x, 2) - a*b*x + 7);
        } else if (x > 10) {
            f = Math.cos(x - 1);
        } else {
            System.out.println("x не належить жодному з діапазонів");
            return;
        }

        System.out.println("f(x) = " + f);

        scanner.close();
    }
}
