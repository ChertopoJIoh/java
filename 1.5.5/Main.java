public class Main {

  private static void show(String operation, Fraction left, Object right, Fraction result) {
    System.out.println(left + " " + operation + " " + right + " = " + result);
  }

  public static void main(String[] args) {
    Fraction f1 = new Fraction(1, 3);
    Fraction f2 = new Fraction(2, 3);
    Fraction f3 = new Fraction(3, 4);
    show("+", f1, f2, f1.sum(f2));
    show("+", f1, 2, f1.sum(2));
    show("-", f3, f1, f3.minus(f1));
    show("-", f3, 1, f3.minus(1));
    show("*", f1, f2, f1.mult(f2));
    show("*", f3, 2, f3.mult(2));
    show("/", f1, f2, f1.div(f2));
    show("/", f3, 3, f3.div(3));
    System.out.println("f1.sum(f2).div(f3).minus(5) = " + f1.sum(f2).div(f3).minus(5));
  }
}
