public class Main {

  public static void main(String[] args) {
    System.out.println(new House(2));
    System.out.println(new House(35));
    System.out.println(new House(91));
    System.out.println("Этажность изменить нельзя: поле final, сеттера нет");
  }
}
