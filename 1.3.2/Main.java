import java.util.Arrays;

public class Main {

  public static void main(String[] args) {
    Polyline first = new Polyline(new Point(1, 5), new Point(2, 8), new Point(5, 3));
    Point[] firstPoints = first.getPoints();
    Polyline second = new Polyline(
        firstPoints[0], new Point(2, -5), new Point(4, -8), firstPoints[2]);
    System.out.println(first);
    System.out.println(second);
    Point start = first.getPoints()[0];
    start.setX(start.getX() + 10);
    start.setY(start.getY() + 10);
    System.out.println(first);
    System.out.println(second);
  }
}
