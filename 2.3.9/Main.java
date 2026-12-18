public class Main {

  public static void main(String[] args) {
    Student vasya = new Student("Вася", grade -> grade == 0 || grade == 1, 1, 0, 1);
    Student petya = new Student("Петя", grade -> grade % 2 == 0, 2, 4, 6);
    System.out.println(vasya);
    System.out.println(petya);
    Demo.attempt(() -> vasya.addGrade(3));
    Demo.attempt(() -> petya.addGrade(3));
    Student free = new Student("Вольный", -100, 100);
    System.out.println(free);
  }
}
