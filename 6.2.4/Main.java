import java.util.*;
public class Main {
  public static void main(String[] args) {
    List<Number> numbers = new ArrayList<>();
    fill(numbers);
    System.out.println(numbers);
  }
  static void fill(List<? super Integer> numbers) {
    for (int i = 1; i <= 100; i++) numbers.add(i);
  }
}
