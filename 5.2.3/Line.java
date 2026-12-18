public class Line {

  private Point start;
  private Point end;

  public Line(Point start, Point end) {
    this.start = copy(start);
    this.end = copy(end);
  }

  public Line(int x1, int y1, int x2, int y2) {
    this(new Point(x1, y1), new Point(x2, y2));
  }

  public Point getStart() {
    return copy(start);
  }

  public Point getEnd() {
    return copy(end);
  }

  public void setStart(Point start) {
    this.start = copy(start);
  }

  public void setEnd(Point end) {
    this.end = copy(end);
  }

  public int getLength() {
    return (int) Math.round(start.distanceTo(end));
  }

  private static Point copy(Point point) {
    if (point instanceof Point3D p) return new Point3D(p.getX(), p.getY(), p.getZ());
    return new Point(point.getX(), point.getY());
  }

  @Override
  public String toString() {
    return "Линия от " + start + " до " + end;
  }

  @Override
  public boolean equals(Object obj) {
    if (!(obj instanceof Line other)) return false;
    return start.equals(other.start) && end.equals(other.end)
        || start.equals(other.end) && end.equals(other.start);
  }

  @Override
  public int hashCode() { return start.hashCode() + end.hashCode(); }

  @Override
  public Line clone() { return new Line(start, end); }
}
