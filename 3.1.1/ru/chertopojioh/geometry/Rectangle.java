package ru.chertopojioh.geometry;

public class Rectangle extends Figure {

  private final double width;
  private final double height;

  public Rectangle(double width, double height) {
    this.width = positive(width);
    this.height = positive(height);
  }

  @Override
  public double area() {
    return width * height;
  }
}
