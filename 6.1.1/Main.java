public class Main {
  public static void main(String[] args) {
    Box<Integer> box = new Box<>();
    box.put(3);
    print(box);
  }
  static <T> void print(Box<T> box) { System.out.println(box.take()); }
}
