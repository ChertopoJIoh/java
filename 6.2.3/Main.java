public class Main {
  public static void main(String[] args) {
    Box<Point> box = new Box<>();
    putOrigin(box);
    System.out.println(box.take());
  }
  static void putOrigin(Box<? super Point3D> box) { box.put(new Point3D(0, 0, 0)); }
}
