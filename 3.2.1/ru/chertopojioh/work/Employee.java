package ru.chertopojioh.work;

public class Employee {

  private final String name;
  private Department department;

  public Employee(String name) {
    this.name = name;
  }

  public Employee(String name, Department department) {
    this(name);
    setDepartment(department);
  }

  public String getName() {
    return name;
  }

  public Department getDepartment() {
    return department;
  }

  public void setDepartment(Department department) {
    if (this.department == department) {
      return;
    }
    Department old = this.department;
    this.department = department;
    if (old != null) {
      old.employees.remove(this);
      if (old.boss == this) old.boss = null;
    }
    if (department != null) {
      department.employees.add(this);
    }
  }

  @Override
  public String toString() {
    if (department == null) {
      return name;
    }
    String title = department.getName() == null ? "" : " " + department.getName();
    Employee boss = department.getBoss();
    if (boss == this) {
      return name + " начальник отдела" + title;
    }
    String result = name + " работает в отделе" + title;
    if (boss != null) {
      result += ", начальник которого " + boss.name;
    }
    return result;
  }
}
