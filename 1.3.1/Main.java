import java.util.Arrays;

public class Main {

  private static class OldStudent {

    String name;
    int[] grades;

    OldStudent(String name, int[] grades) {
      this.name = name;
      this.grades = grades;
    }

    @Override
    public String toString() {
      return name + ": " + Arrays.toString(grades);
    }
  }

  public static void main(String[] args) {
    OldStudent vasya = new OldStudent("Вася", new int[] {3, 4, 5});
    OldStudent petya = new OldStudent("Петя", null);
    petya.grades = vasya.grades;
    petya.grades[0] = 5;
    System.out.println(vasya);
    System.out.println(petya);
    System.out.println("У Васи и Пети одна ссылка на один массив, поэтому он изменился у обоих");
    int[] copy = Arrays.copyOf(vasya.grades, vasya.grades.length);
    OldStudent andrey = new OldStudent("Андрей", copy);
    vasya.grades[1] = 2;
    System.out.println(vasya);
    System.out.println(andrey);
  }
}
