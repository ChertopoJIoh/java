import java.util.*;
import java.util.function.*;
public class Main {
  public static void main(String[] args) {
    List<List<Integer>> bySign = collect(List.of(1, -3, 7),
        () -> List.of(new ArrayList<>(), new ArrayList<>()),
        (groups, n) -> groups.get(n < 0 ? 1 : 0).add(n));
    System.out.println(bySign);
    Map<Integer, List<String>> byLength = collect(List.of("qwerty", "asdfg", "zx", "qw"),
        LinkedHashMap::new,
        (groups, word) -> groups.computeIfAbsent(word.length(), k -> new ArrayList<>()).add(word));
    System.out.println(byLength.values());
    Set<String> unique = collect(List.of("qwerty", "asdfg", "qwerty", "qw"),
        LinkedHashSet::new, Set::add);
    System.out.println(unique);
  }
  static <T, P> P collect(List<T> input, Supplier<P> create, BiConsumer<P, T> add) {
    P result = create.get();
    for (T value : input) add.accept(result, value);
    return result;
  }
}
