public class Main {
  public static void main(String[] args) {
    System.out.println(divide("нет", "24", "3", "x", "2"));
  }
  static double divide(String... values) {
    Double result = null;
    for (String value : values) {
      if (value == null) continue;
      double number;
      try {
        number = Double.parseDouble(value);
      } catch (NumberFormatException ignored) {
        continue;
      }
      result = result == null ? number : result / number;
    }
    if (result == null) throw new IllegalArgumentException("Нет чисел");
    return result;
  }
}
