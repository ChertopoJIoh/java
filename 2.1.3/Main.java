import java.lang.reflect.Modifier;
import java.util.Arrays;

public class Main {

  public static void main(String[] args) {
    City x = new TwoWayCity("X");
    City y = new TwoWayCity("Y");
    City z = new City("Z");
    x.addRoad(y, 7);
    x.addRoad(z, 2);
    System.out.println(x);
    System.out.println(y);
    System.out.println(z);
    x.removeRoad(y);
    System.out.println(x);
    System.out.println(y);
  }
}
