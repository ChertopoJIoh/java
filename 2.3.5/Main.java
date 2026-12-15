public class Main {

  public static double totalLength(Measurable... objects) {
    double length = 0;
    for (Measurable object : objects) {
      length += object.length();
    }
    return length;
  }

  public static void main(String[] args) {
    Line line = new Line(0, 0, 3, 4);
    Polyline polyline = new Polyline(new Point(0, 0), new Point(2, 0), new Point(3, 1));
    System.out.println(totalLength(line, polyline));
  }
}
