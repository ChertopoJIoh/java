import java.util.*;
import java.util.function.*;
public class Main {
  public static void main(String[] args) {
    System.out.println(map(List.of("qwerty", "asdfg", "zx"), String::length));
    System.out.println(map(List.of(1, -3, 7), Math::abs));
    List<int[]> arrays = List.of(new int[]{2, 8}, new int[]{-3, -1});
    System.out.println(map(arrays, a -> Arrays.stream(a).max().orElseThrow()));
  }
  static <T, P> List<P> map(List<T> input, Function<? super T, ? extends P> function) {
    List<P> result = new ArrayList<>();
    for (T value : input) result.add(function.apply(value));
    return result;
  }
}
