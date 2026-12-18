public class Main {

  public static void main(String[] args) {
    System.out.println(new House(3));
    Demo.attempt(() -> new House(-3));
    Demo.attempt(() -> new House(0));
  }
}
