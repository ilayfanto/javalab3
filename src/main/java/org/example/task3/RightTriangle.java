package org.example.task3;


public class RightTriangle extends Triangle {


    public RightTriangle(double legA, double legB) {
        // Передаём в супер-конструктор два катета и вычисленную гипотенузу
        super(legA, legB, Math.sqrt(legA * legA + legB * legB));
    }

    /**
     * Переопределённая площадь для прямоугольного треугольника:
     * S = (катет1 * катет2) / 2 — проще и точнее, чем Герон.
     */
    @Override
    public double area() {
        return (a * b) / 2;
    }

    public double getHypotenuse() {
        return c;
    }
}