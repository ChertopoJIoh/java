public class Main {

  public static void main(String[] args) {
    Student student = new Student("Вася", 3, 4);
    student.addGrade(5);
    Demo.attempt(() -> student.addGrade(1));
    Demo.attempt(() -> student.addGrade(6));
    Demo.attempt(() -> new Student("Петя", 4, 7));
    int[] grades = student.getGrades();
    grades[0] = 100;
    System.out.println(student);
  }
}
