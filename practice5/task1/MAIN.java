package com.algoritmation.pykal.practice5.task1;

import java.lang.Math;

public class MAIN {
    public static void main(String[] args) {
        // variant 1

        final double a = -0.5; // final - константа в Java
        final double b = 1.7;
        final double t = 0.44;

        double x = Math.exp(-b * t) * Math.sin(a * t + b) - Math.sqrt(Math.abs(b * t + a));

        double y = b * Math.sin(a * Math.pow(t, 2) * Math.cos(2 * t)) -1;

        // Math.exp - число єйлера у степені
        // Math.sqrt - квадратний корінь числа
        // Math.abs - абсолютне значення
        // Math.sin - сінус функції
        // Math.cos - косінус функції

        System.out.println("x = " + x);
        System.out.println("y = " + y);
    }
}
