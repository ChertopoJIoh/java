import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
public class Main {
  public static void main(String[] args) {
    Student a = new Student("Анна", 5);
    Student b = new Student("Борис", grade -> false);
    System.out.println(addGrades(List.of(a, b)));
    System.out.println(a);
  }
  static boolean addGrades(List<Student> students) {
    List<Student> updated = new ArrayList<>();
    try {
      for (Student student : students) {
        student.addGrade(ThreadLocalRandom.current().nextInt(1, 11));
        updated.add(student);
      }
      return true;
    } catch (InvalidGradeException error) {
      for (int i = updated.size() - 1; i >= 0; i--) updated.get(i).undoLastGrade();
      return false;
    }
  }
}
