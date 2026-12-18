import java.lang.reflect.Modifier;
import java.util.Arrays;

public class Main {

  public static void main(String[] args) {
    Point flat = new Point(1, 2);
    Point volume = new Point3D(4, 5, 6);
    System.out.println(flat);
    System.out.println(volume);
    System.out.println("Point sealed: " + Point.class.isSealed());
    System.out.println("Наследники: " + Arrays.stream(Point.class.getPermittedSubclasses())
        .map(Class::getSimpleName).toList());
  }
}
