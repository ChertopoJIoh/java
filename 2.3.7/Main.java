import java.util.ArrayList;
import java.util.List;

public class Main {

  public static void main(String[] args) {
    Square square = new Square(0, 0, 4);
    Polyline tail = new Polyline(new Point(0, 4), new Point(-4, 4), new Point(-4, 0));
    Polyline result = combine(square, tail);
    System.out.println(result);
    System.out.printf("Длина: %.2f%n", result.getLength());
  }

  private static Polyline combine(HasPolyline... objects) {
    List<Point> points = new ArrayList<>();
    for (HasPolyline object : objects) {
      for (Point point : object.getPolyline().getPoints()) {
        if (points.isEmpty() || !same(points.get(points.size() - 1), point)) {
          points.add(point);
        }
      }
    }
    return new Polyline(points.toArray(new Point[0]));
  }

  private static boolean same(Point first, Point second) {
    return first.getX() == second.getX() && first.getY() == second.getY();
  }
}
