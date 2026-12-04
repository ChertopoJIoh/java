public class Main {

  public static void main(String[] args) {
    Square square = new Square(0, 0, 4);
    Demo.attempt(() -> new Square(0, 0, -5));
    Demo.attempt(() -> new Square(0, 0, 0));
    square.setSide(10);
    System.out.println(square + ", сторона: " + square.getSide());
    Demo.attempt(() -> square.setSide(-1));
    System.out.println(square);
  }
}
