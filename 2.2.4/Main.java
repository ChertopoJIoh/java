public class Main {

  public static void main(String[] args) {
    Figure[] figures = {
        new Circle(1.5), new SquareFigure(4), new Rectangle(2, 5), new Triangle(3, 4, 5)
    };
    for (Figure figure : figures) {
      System.out.printf("%s: %.2f%n", figure.getClass().getSimpleName(), figure.area());
    }
  }
}
