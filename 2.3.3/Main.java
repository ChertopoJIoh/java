public class Main {

  public static void main(String[] args) {
    Figure[] figures = {
        new Circle(1.5), new SquareFigure(4), new Circle(2), new SquareFigure(1)
    };
    System.out.printf("Общая площадь: %.2f%n", totalArea(figures));
  }

  private static double totalArea(Figure... figures) {
    double area = 0;
    for (Figure figure : figures) {
      area += figure.area();
    }
    return area;
  }
}
