public class Main {
  public static void main(String[] args) {
    Point original = new Point3D(1, 2, 3);
    Point copy = original.clone();
    System.out.println(original != copy && original.equals(copy));
  }

}
