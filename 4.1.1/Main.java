public class Main {
  public static void main(String[] args) {
    Student student = new Student("Анна", grade -> grade >= 2 && grade <= 5);
    try {
      student.addGrade(7);
    } catch (InvalidGradeException error) {
      System.out.println(error.getMessage());
    }
  }

}
