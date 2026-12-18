import java.util.*;
import java.util.function.*;
public class Main {
  public static void main(String[] args) {
    System.out.println(filter(List.of("qwerty", "asdfg", "zx"), s -> s.length() >= 3));
    System.out.println(filter(List.of(1, -3, 7), n -> n <= 0));
    List<int[]> arrays = List.of(new int[]{-1, 0}, new int[]{1, 2});
    for (int[] array : filter(arrays, a -> Arrays.stream(a).noneMatch(n -> n > 0))) {
      System.out.println(Arrays.toString(array));
    }
  }
  static <T> List<T> filter(List<T> input, Predicate<? super T> keep) {
    List<T> result = new ArrayList<>();
    for (T value : input) if (keep.test(value)) result.add(value);
    return result;
  }
}
