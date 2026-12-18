public class Main {
  public static void main(String[] args) {
    Line<Point3D> line = new Line<>(new Point3D(-7, 2, 3), new Point3D(0, 0, 0));
    shift(line);
    System.out.println(line);
  }
  static void shift(Line<?> line) {
    shiftStart(line);
  }

  private static <P extends Point> void shiftStart(Line<P> line) {
    P start = line.getStart();
    int x = start.getX();
    start.setX(Math.addExact(x, x < 0 ? -10 : 10));
    line.setStart(start);
  }
}
