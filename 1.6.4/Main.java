public class Main {

  public static void main(String[] args) {
    System.out.println(new Fraction(1, -2));
    System.out.println(new Fraction(-1, -2));
    System.out.println(new Fraction(-3, 6));
    Demo.attempt(() -> new Fraction(1, 0));
    System.out.println("Дробь неизменяема: поля final, сеттеров нет, операции возвращают новую");
  }
}
