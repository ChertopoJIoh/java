import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

  public static Polyline combine(PolylineSource... sources) {
    List<Point> points = new ArrayList<>();
    for (PolylineSource source : sources) {
      Collections.addAll(points, source.getPolyline().getPoints());
    }
    return new Polyline(points.toArray(new Point[0]));
  }

  public static void main(String[] args) {
    Square square = new Square(0, 0, 4);
    Polyline line = new Polyline(new Point(5, 4), new Point(5, 7));
    System.out.println(combine(square, line));
  }
}
