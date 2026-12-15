public class Main {

  public static void main(String[] args) {
    Student vasya = new Student("Вася", grade -> grade == 0 || grade == 1, 1, 0);
    Student petya = new Student("Петя", grade -> grade % 2 == 0, 2, 8);
    vasya.addGrade(1);
    petya.addGrade(-4);
    System.out.println(vasya);
    System.out.println(petya);
  }
}
