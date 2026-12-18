public class Main {

  public static void main(String[] args) {
    Person lev = new Person("Лев");
    Person sergey = new Person(lev, new Name("Сергей", "Пушкин"));
    Person alexander = new Person(sergey, "Александр");
    System.out.println("Фамилия: " + alexander.getLastName());
    System.out.println("Имя: " + alexander.getFirstName());
    System.out.println("Отчество: " + alexander.getMiddleName());
    System.out.println(alexander);
  }
}
