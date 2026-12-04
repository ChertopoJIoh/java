public class Main {

  public static void main(String[] args) {
    Person lev = new Person("Лев");
    Person sergey = new Person(lev, new Name("Сергей", "Пушкин"));
    System.out.println("Отец: " + sergey.getFather());
    System.out.println("Имя: " + sergey.getName());
    System.out.println("Отца можно задать только в конструкторе, сеттера нет");
  }
}
