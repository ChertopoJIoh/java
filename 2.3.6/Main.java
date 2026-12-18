public class Main {

  public static void main(String[] args) {
    Square square = new Square(5, 3, 23);
    Polyline chain = square.getPolyline();
    System.out.println(square);
    System.out.println(chain);
    System.out.printf("Длина ломаной: %.2f%n", chain.getLength());
    System.out.println("Периметр квадрата: " + 4 * square.getSide());
  }
}
