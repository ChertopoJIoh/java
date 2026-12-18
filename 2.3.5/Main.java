public class Main {

  public static void main(String[] args) {
    Line line = new Line(1, 1, 10, 15);
    Polyline chain = new Polyline(new Point(1, 5), new Point(2, 8), new Point(5, 3));
    System.out.printf("Длина линии: %.2f%n", line.getLength());
    System.out.printf("Длина ломаной: %.2f%n", chain.getLength());
    System.out.printf("Суммарная длина: %.2f%n", totalLength(line, chain));
  }

  private static double totalLength(Measurable... objects) {
    double length = 0;
    for (Measurable object : objects) {
      length += object.getLength();
    }
    return length;
  }
}
