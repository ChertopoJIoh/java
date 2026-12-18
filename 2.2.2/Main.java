public class Main {

  public static void main(String[] args) {
    Number number = new Fraction(7, 2);
    System.out.println(number + ": int " + number.intValue() + ", long " + number.longValue()
        + ", float " + number.floatValue() + ", double " + number.doubleValue());
  }
}
