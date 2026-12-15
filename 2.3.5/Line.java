public class Line implements Measurable {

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
    return new Point(point.getX(), point.getY());
  }

  @Override
  public double length() {
    return getLength();
  }

  @Override
  public String toString() {
    return "Линия от " + start + " до " + end;
  }
}
