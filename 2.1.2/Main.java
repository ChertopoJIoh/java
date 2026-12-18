import java.lang.reflect.Modifier;
import java.util.Arrays;

public class Main {

  public static void main(String[] args) {
    Point[] points = {new Point(0, 0), new Point(4, 0), new Point(4, 3)};
    Polyline open = new Polyline(points);
    Polyline closed = new ClosedPolyline(points);
    System.out.println(open + ", длина " + open.getLength());
    System.out.println(closed + ", длина " + closed.getLength());
  }
}
