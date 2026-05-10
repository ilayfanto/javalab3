package org.example.task3;


public class Triangle {
    protected double a;
    protected double b;
    protected double c;

    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }


    public double perimeter() {
        return a + b + c;
    }

    /**
     * Площадь — по формуле Герона:
     * S = sqrt(p * (p-a) * (p-b) * (p-c)), где p — полупериметр.
     */
    public double area() {
        double p = perimeter() / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }


    public boolean isValid() {
        return a + b > c && a + c > b && b + c > a;
    }

    public double getA() { return a; }
    public double getB() { return b; }
    public double getC() { return c; }
}