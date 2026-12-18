public class Main {

  public static void main(String[] args) {
    Student vasya = new Student("Вася", 3, 4, 5, 4);
    Student petya = new Student("Петя", 5, 5, 5, 5);
    for (Student student : new Student[] {vasya, petya}) {
      System.out.println(student.getName() + ": средний балл " + student.getAverage()
          + ", отличник: " + student.isExcellent());
    }
  }
}
