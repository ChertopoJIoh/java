import java.util.Arrays;

public class Main {

  public static void main(String[] args) {
    City a = new City("A");
    City b = new City("B");
    City c = new City("C");
    City d = new City("D");
    City e = new City("E");
    City f = new City("F");
    a.addRoad(b, 5);
    a.addRoad(f, 1);
    a.addRoad(d, 6);
    b.addRoad(a, 5);
    b.addRoad(c, 3);
    c.addRoad(b, 3);
    c.addRoad(d, 4);
    d.addRoad(a, 6);
    d.addRoad(c, 4);
    d.addRoad(e, 2);
    e.addRoad(f, 2);
    f.addRoad(b, 1);
    f.addRoad(e, 2);
    for (City city : new City[] {a, b, c, d, e, f}) {
      System.out.println(city);
    }
  }
}
