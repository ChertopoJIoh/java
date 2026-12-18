import java.lang.reflect.Modifier;
import java.util.Arrays;

public class Main {

  public static void main(String[] args) {
    System.out.println("Дробь final: " + Modifier.isFinal(Fraction.class.getModifiers()));
  }
}
