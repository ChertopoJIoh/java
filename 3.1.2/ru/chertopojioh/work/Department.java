package ru.chertopojioh.work;

import java.util.ArrayList;
import java.util.List;

public class Department {

  private final String name;
  private Employee boss;
  private final List<Employee> employees = new ArrayList<>();

  public Department(String name) {
    this.name = name;
  }

  public String getName() {
    return name;
  }

  public Employee getBoss() {
    return boss;
  }

  public List<Employee> getEmployees() {
    return new ArrayList<>(employees);
  }

  public void add(Employee employee) {
    if (employee == null || employees.contains(employee)) {
      return;
    }
    employees.add(employee);
    employee.setDepartment(this);
  }

  public void remove(Employee employee) {
    if (!employees.remove(employee)) {
      return;
    }
    if (boss == employee) {
      boss = null;
    }
    if (employee.getDepartment() == this) {
      employee.setDepartment(null);
    }
  }

  public void setBoss(Employee employee) {
    add(employee);
    boss = employee;
  }
}
