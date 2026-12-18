public class Main {
  public static void main(String[] args) {
    City end = new City("C");
    City a = new City("A", new Road(end, 2));
    City b = new TwoWayCity("B");
    b.addRoad(end, 8);
    System.out.println(a.equals(b));
  }

}
