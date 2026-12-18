public class Main {
  public static void main(String[] args) {
    ComparableValue<String> word = "abc"::compareTo;
    System.out.println(word.compare("abc"));
  }

}
