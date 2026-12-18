import java.util.Arrays;
import java.util.Objects;
import java.util.function.IntPredicate;

public class Student implements ComparableValue<Student> {

  private final String name;
  private final IntPredicate gradeRule;
  private int[] grades = new int[0];

  public Student(String name, int... grades) {
    this(name, grade -> true, grades);
  }

  public Student(String name, IntPredicate gradeRule, int... grades) {
    this.name = name;
    this.gradeRule = Objects.requireNonNull(gradeRule, "Правило проверки оценки обязательно");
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
    if (!gradeRule.test(grade)) {
      throw new InvalidGradeException(name);
    }
    grades = Arrays.copyOf(grades, grades.length + 1);
    grades[grades.length - 1] = grade;
  }

  @Override
  public String toString() {
    return name + ": " + Arrays.toString(grades);
  }

  @Override
  public boolean equals(Object obj) {
    return obj instanceof Student other && Objects.equals(name, other.name)
        && Double.compare(getAverage(), other.getAverage()) == 0;
  }

  @Override
  public int hashCode() { return Objects.hash(name, getAverage()); }

  @Override
  public int compare(Student other) { return Double.compare(getAverage(), other.getAverage()); }
}
