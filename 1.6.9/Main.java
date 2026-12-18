public class Main {

  public static void main(String[] args) {
    City a = new City("A");
    City b = new City("B");
    City c = new City("C");
    a.addRoad(b, 5);
    a.addRoad(b, 7);
    a.addRoad(c, 3);
    System.out.println(a);
    a.removeRoad(b);
    System.out.println(a);
    City d = new City("D", new Road(a, 1), new Road(a, 2));
    System.out.println(d);
  }
}
