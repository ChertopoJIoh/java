public class Main {

  public static void main(String[] args) {
    Person lev = new Person("Лев");
    Person sergey = new Person(lev, new Name("Сергей", "Пушкин"));
    Person alexander = new Person(sergey, "Александр");
    System.out.println(lev);
    System.out.println(sergey);
    System.out.println(alexander);
  }
}
