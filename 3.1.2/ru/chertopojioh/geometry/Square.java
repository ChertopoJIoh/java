package ru.chertopojioh.geometry;

public class Square implements HasPolyline {

  private final Point topLeft;
  private int side;

  public Square(Point topLeft, int side) {
    this.topLeft = new Point(topLeft.getX(), topLeft.getY());
    setSide(side);
  }

  public Square(int x, int y, int side) {
    this(new Point(x, y), side);
  }

  public int getSide() {
    return side;
  }

  public void setSide(int side) {
    if (side <= 0) {
      throw new IllegalArgumentException("Сторона квадрата должна быть больше нуля: " + side);
    }
    this.side = side;
  }

  @Override
  public Polyline getPolyline() {
    int x = topLeft.getX();
    int y = topLeft.getY();
    return new ClosedPolyline(
        new Point(x, y),
        new Point(x + side, y),
        new Point(x + side, y + side),
        new Point(x, y + side));
  }

  @Override
  public String toString() {
    return "Квадрат в точке " + topLeft + " со стороной " + side;
  }
}
