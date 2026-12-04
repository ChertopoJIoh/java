public class Main {

  public static void main(String[] args) {
    System.out.println(new Name("Иван"));
    System.out.println(new Name(null, "Иванов", null));
    Demo.attempt(() -> new Name(null));
    Demo.attempt(() -> new Name(""));
    Demo.attempt(() -> new Name(" ", null, ""));
    System.out.println("Имя неизменяемо: поля final, сеттеров нет");
  }
}
