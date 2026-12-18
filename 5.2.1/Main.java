public class Main {
  public static void main(String[] args) {
    Fraction original = new Fraction(2, 3);
    Fraction copy = original.clone();
    System.out.println(original != copy && original.equals(copy));
  }

}
