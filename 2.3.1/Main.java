public class Main {

  public static void main(String[] args) {
    System.out.printf("Integer, Дробь, Double: %.2f%n", sum(1, new Fraction(1, 2), 2.5));
    System.out.printf("Double, Дробь, Integer, Дробь: %.2f%n",
        sum(2.5, new Fraction(3, 4), 7, new Fraction(1, 4)));
    System.out.printf("Дробь, Integer: %.2f%n", sum(new Fraction(1, 3), 4));
  }

  private static double sum(Number... values) {
    if (values.length == 0) {
      throw new IllegalArgumentException("Нужно передать хотя бы одно число");
    }
    double result = 0;
    for (Number value : values) {
      result += value.doubleValue();
    }
    return result;
  }
}
