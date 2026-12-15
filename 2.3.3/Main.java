public class Main {

  public static double totalArea(Figure... figures) {
    double area = 0;
    for (Figure figure : figures) {
      area += figure.area();
    }
    return area;
  }

  public static void main(String[] args) {
    System.out.println(totalArea(new Circle(2), new SquareFigure(3),
        new Circle(1), new SquareFigure(4)));
  }
}
