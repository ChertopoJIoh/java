import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;
public class Main {
  public static void main(String[] args) {
    if (args.length != 2) {
      System.out.println("Usage: java Main X Y");
      return;
    }
    System.out.println(power(args[0], args[1]));
  }
  static double power(String x, String y) {
    return pow(parseInt(x), parseInt(y));
  }
}
