public sealed class Point permits Point3D {

  private int x;
  private int y;

  public Point(int x, int y) {
    this.x = x;
    this.y = y;
  }

  public int getX() {
    return x;
  }

  public int getY() {
    return y;
  }

  public void setX(int x) {
    this.x = x;
  }

  public void setY(int y) {
    this.y = y;
  }

  public double distanceTo(Point other) {
    return Math.hypot(x - other.x, y - other.y);
  }

  @Override
  public Point clone() { return new Point(x, y); }

  @Override
  public String toString() {
    return "{" + x + ";" + y + "}";
  }

  @Override
  public boolean equals(Object obj) {
    return obj instanceof Point other && getClass() == other.getClass()
        && x == other.x && y == other.y;
  }

  @Override
  public int hashCode() { return 31 * x + y; }
}
