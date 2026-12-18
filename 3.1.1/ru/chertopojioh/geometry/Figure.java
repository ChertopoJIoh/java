package ru.chertopojioh.geometry;

public abstract class Figure {

  public abstract double area();

  protected static double positive(double value) {
    if (value <= 0) {
      throw new IllegalArgumentException("Размер должен быть положительным: " + value);
    }
    return value;
  }
}
