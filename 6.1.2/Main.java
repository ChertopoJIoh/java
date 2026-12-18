public class Main {
  public static void main(String[] args) {
    print(new Storage<Integer>(null), 0);
    print(new Storage<>(99), -1);
    print(new Storage<String>(null), "default");
    print(new Storage<>("hello"), "hello world");
  }
  static <T> void print(Storage<T> storage, T fallback) {
    System.out.println(storage.getOrElse(fallback));
  }
}
