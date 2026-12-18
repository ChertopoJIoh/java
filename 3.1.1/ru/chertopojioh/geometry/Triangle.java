package ru.chertopojioh.geometry;

public class Triangle extends Figure {

  private final double a;
  private final double b;
  private final double c;

  public Triangle(double a, double b, double c) {
    this.a = positive(a);
    this.b = positive(b);
    this.c = positive(c);
    if (a + b <= c || a + c <= b || b + c <= a) {
      throw new IllegalArgumentException("Треугольник с такими сторонами не существует");
    }
  }

  @Override
  public double area() {
    double p = (a + b + c) / 2;
    return Math.sqrt(p * (p - a) * (p - b) * (p - c));
  }
}
