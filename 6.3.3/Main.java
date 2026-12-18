import java.util.*;
import java.util.function.*;
public class Main {
  public static void main(String[] args) {
    System.out.println(reduce(List.of("qwerty", "asdfg", "zx"), "", String::concat));
    System.out.println(reduce(List.of(1, -3, 7), 0, Integer::sum));
    List<List<Integer>> groups = List.of(List.of(1, 2), List.of(), List.of(3));
    System.out.println(reduce(groups.stream().map(List::size).toList(), 0, Integer::sum));
    System.out.println(reduce(List.of(), 0, Integer::sum));
  }
  static <T> T reduce(List<T> input, T identity, BinaryOperator<T> combine) {
    T result = Objects.requireNonNull(identity);
    for (T value : input) result = Objects.requireNonNull(combine.apply(result, value));
    return result;
  }
}
