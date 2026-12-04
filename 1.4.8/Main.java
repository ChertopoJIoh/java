public class Main {

  public static void main(String[] args) {
    City a = new City("A");
    City b = new City("B", new Road(a, 5));
    System.out.println(a);
    System.out.println(b);
  }
}
