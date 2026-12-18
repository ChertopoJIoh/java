import java.util.*;
import java.util.Arrays;
import java.util.stream.Collectors;

public class Polyline implements HasPolyline {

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

  @Override
  public Polyline getPolyline() {
    return new Polyline(getPoints());
  }

  public double getLength() {
    double length = 0;
    for (int i = 1; i < points.length; i++) {
      length += points[i - 1].distanceTo(points[i]);
    }
    return length;
  }

  @Override
  public String toString() {
    return Arrays.stream(points)
        .map(Point::toString)
        .collect(Collectors.joining(",", "Линия [", "]"));
  }

  List<Point> path() { return Arrays.asList(getPoints()); }

  @Override
  public boolean equals(Object obj) {
    if (!(obj instanceof Polyline other)) return false;
    List<Point> forward = path();
    List<Point> reverse = new ArrayList<>(other.path());
    if (forward.equals(reverse)) return true;
    Collections.reverse(reverse);
    return forward.equals(reverse);
  }

  @Override
  public int hashCode() {
    List<Point> reverse = new ArrayList<>(path());
    int forwardHash = reverse.hashCode();
    Collections.reverse(reverse);
    return forwardHash + reverse.hashCode();
  }
}
