public class Main {

  public static void main(String[] args) {
    Square square = new Square(1, 2, 5);
    Polyline outline = square.getPolyline();
    System.out.println(outline);
    System.out.println("Периметр: " + outline.getLength());
  }
}
