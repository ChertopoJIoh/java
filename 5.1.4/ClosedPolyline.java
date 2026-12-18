import java.util.*;
public class ClosedPolyline extends Polyline {

  public ClosedPolyline(Point... points) {
    super(points);
  }

  @Override
  public double getLength() {
    Point[] points = getPoints();
    if (points.length < 2) {
      return super.getLength();
    }
    return super.getLength() + points[points.length - 1].distanceTo(points[0]);
  }

  @Override
  List<Point> path() {
    List<Point> path = new ArrayList<>(super.path());
    if (path.size() > 1) path.add(path.get(0));
    return path;
  }
}
