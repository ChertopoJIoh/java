package ru.chertopojioh.geometry;

public class Circle extends Figure {

  private final double radius;

  public Circle(double radius) {
    this.radius = positive(radius);
  }

  @Override
  public double area() {
    return Math.PI * radius * radius;
  }
}
