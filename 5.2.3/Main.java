public class Main {
  public static void main(String[] args) {
    Line original = new Line(0, 0, 2, 3);
    Line copy = original.clone();
    System.out.println(original != copy && original.equals(copy));
  }

}
