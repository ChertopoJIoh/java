public final class Fraction extends Number {

  private final int numerator;
  private final int denominator;

  public Fraction(int numerator, int denominator) {
    if (denominator == 0) {
      throw new IllegalArgumentException("Знаменатель не может быть равен нулю");
    }
    if (denominator < 0) {
      numerator = -numerator;
      denominator = -denominator;
    }
    this.numerator = numerator;
    this.denominator = denominator;
  }

  public Fraction sum(Fraction other) {
    return reduced(
        (long) numerator * other.denominator + (long) other.numerator * denominator,
        (long) denominator * other.denominator);
  }

  public Fraction sum(int value) {
    return sum(new Fraction(value, 1));
  }

  public Fraction minus(Fraction other) {
    return reduced(
        (long) numerator * other.denominator - (long) other.numerator * denominator,
        (long) denominator * other.denominator);
  }

  public Fraction minus(int value) {
    return minus(new Fraction(value, 1));
  }

  public Fraction mult(Fraction other) {
    return reduced((long) numerator * other.numerator, (long) denominator * other.denominator);
  }

  public Fraction mult(int value) {
    return mult(new Fraction(value, 1));
  }

  public Fraction div(Fraction other) {
    return reduced((long) numerator * other.denominator, (long) denominator * other.numerator);
  }

  public Fraction div(int value) {
    return div(new Fraction(value, 1));
  }

  private static Fraction reduced(long numerator, long denominator) {
    long divisor = gcd(Math.abs(numerator), Math.abs(denominator));
    if (divisor == 0) {
      divisor = 1;
    }
    return new Fraction(
        Math.toIntExact(numerator / divisor), Math.toIntExact(denominator / divisor));
  }

  private static long gcd(long a, long b) {
    return b == 0 ? a : gcd(b, a % b);
  }

  @Override
  public int intValue() {
    return numerator / denominator;
  }

  @Override
  public long longValue() {
    return numerator / denominator;
  }

  @Override
  public float floatValue() {
    return (float) numerator / denominator;
  }

  @Override
  public double doubleValue() {
    return (double) numerator / denominator;
  }

  @Override
  public String toString() {
    return numerator + "/" + denominator;
  }

  @Override
  public boolean equals(Object obj) {
    return obj instanceof Fraction other && numerator == other.numerator
        && denominator == other.denominator;
  }

  @Override
  public int hashCode() { return 31 * numerator + denominator; }

  @Override
  public Fraction clone() { return new Fraction(numerator, denominator); }
}
