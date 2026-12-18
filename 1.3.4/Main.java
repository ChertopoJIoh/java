import java.util.Arrays;

public class Main {

  public static void main(String[] args) {
    Department it = new Department("IT");
    Employee petrov = new Employee("Петров", it);
    Employee kozlov = new Employee("Козлов", it);
    Employee sidorov = new Employee("Сидоров", it);
    it.setBoss(kozlov);
    System.out.println(petrov);
    System.out.println(kozlov);
    System.out.println(sidorov);
    System.out.println("Коллеги Сидорова: " + sidorov.getDepartment().getEmployees().stream()
        .map(Employee::getName).toList());
  }
}
