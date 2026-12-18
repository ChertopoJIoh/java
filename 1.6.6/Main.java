public class Main {

  public static void main(String[] args) {
    Point shared = new Point(1, 1);
    Line first = new Line(shared, new Point(5, 5));
    Line second = new Line(shared, new Point(7, 7));
    shared.setX(100);
    System.out.println(first);
    System.out.println(second);
    Point start = first.getStart();
    start.setX(50);
    System.out.println(first);
    first.setStart(new Point(0, 0));
    first.setEnd(new Point(3, 4));
    System.out.println(first + ", начало " + first.getStart() + ", конец " + first.getEnd());
  }
}
