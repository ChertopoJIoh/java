public class Main {
  public static void main(String[] args) {
    Point a = new Point(1, 2), b = new Point(3, 4), c = new Point(7, 8);
    System.out.println(new ClosedPolyline(a, b, c).equals(new Polyline(a, b, c, a)));
  }

}
