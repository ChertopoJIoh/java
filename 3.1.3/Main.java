import java.math.BigInteger;
public class Main {
  public static void main(String[] args) {
    System.out.println(sum(7, new Fraction(11, 3), 3.21, new BigInteger("12345678912345678912")));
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
