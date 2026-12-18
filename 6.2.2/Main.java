import java.util.List;
public class Main {
  public static void main(String[] args) {
    Box<Integer> a = new Box<>();
    a.put(-3);
    Box<Double> b = new Box<>();
    b.put(-2.5);
    System.out.println(maximum(List.of(a, b)));
  }
  static double maximum(List<? extends Box<? extends Number>> boxes) {
    Double maximum = null;
    for (Box<? extends Number> box : boxes) {
      Number value = box.peek();
      if (value != null) maximum = maximum == null ? value.doubleValue() : Math.max(maximum, value.doubleValue());
    }
    if (maximum == null) throw new IllegalArgumentException("Нет значений");
    return maximum;
  }
}
