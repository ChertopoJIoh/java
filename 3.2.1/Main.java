import ru.chertopojioh.work.*;
public class Main {
  public static void main(String[] args) {
    Department sales = new Department("Sales");
    Employee head = new Employee("Anna");
    sales.setBoss(head);
    System.out.println(head);
    head.setDepartment(null);
    System.out.println(sales.getBoss());
  }

}
