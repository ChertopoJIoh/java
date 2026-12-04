import java.util.Arrays;

public class Student {

  private final String name;
  private int[] grades = new int[0];

  public Student(String name, int... grades) {
    this.name = name;
    for (int grade : grades) {
      put(grade);
    }
  }

  public String getName() {
    return name;
  }

  public void addGrade(int grade) {
    put(grade);
  }

  public int[] getGrades() {
    return grades.clone();
  }

  public double getAverage() {
    return Arrays.stream(grades).average().orElse(0);
  }

  public boolean isExcellent() {
    return grades.length > 0 && Arrays.stream(grades).allMatch(grade -> grade == 5);
  }

  private void put(int grade) {
    if (grade < 2 || grade > 5) {
      throw new IllegalArgumentException("Оценка должна быть от 2 до 5: " + grade);
    }
    grades = Arrays.copyOf(grades, grades.length + 1);
    grades[grades.length - 1] = grade;
  }

  @Override
  public String toString() {
    return name + ": " + Arrays.toString(grades);
  }
}
