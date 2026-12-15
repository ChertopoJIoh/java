import java.util.Arrays;
import java.util.stream.Collectors;

public class Polyline implements Measurable {

  private Point[] points;

  public Polyline(Point... points) {
    this.points = points.clone();
  }

  public void addPoints(Point... newPoints) {
    Point[] result = Arrays.copyOf(points, points.length + newPoints.length);
    System.arraycopy(newPoints, 0, result, points.length, newPoints.length);
    points = result;
  }

  public Point[] getPoints() {
    return points.clone();
  }

  public double getLength() {
    double length = 0;
    for (int i = 1; i < points.length; i++) {
      length += points[i - 1].distanceTo(points[i]);
    }
    return length;
  }

  @Override
  public double length() {
    return getLength();
  }

  @Override
  public String toString() {
    return Arrays.stream(points)
        .map(Point::toString)
        .collect(Collectors.joining(",", "Линия [", "]"));
  }
}
