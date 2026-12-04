public class Main {

  public static void main(String[] args) {
    Square square = new Square(new Point(5, 3), 23);
    Polyline chain = square.getPolyline();
    System.out.println(square);
    System.out.printf("Длина: %.2f%n", chain.getLength());
    Point[] points = chain.getPoints();
    Point last = points[points.length - 1];
    last.setX(15);
    last.setY(25);
    System.out.println(chain);
    System.out.printf("Длина: %.2f%n", chain.getLength());
  }
}
