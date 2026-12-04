public class Main {

  public static void main(String[] args) {
    Department it = new Department("IT");
    Department hr = new Department("HR");
    Employee petrov = new Employee("Петров", it);
    Employee kozlov = new Employee("Козлов");
    it.setBoss(kozlov);
    System.out.println(petrov);
    System.out.println(kozlov);
    hr.setBoss(kozlov);
    System.out.println(kozlov);
    System.out.println(petrov);
    System.out.println("У IT начальник: " + it.getBoss());
  }
}
