public class Main {

  public static void main(String[] args) {
    Cat barsik = new Cat("Барсик");
    Cat murka = new Cat("Мурка");
    Robot robot = new Robot();
    meowAll(barsik, murka, robot);
    barsik.meow(3);
  }

  private static void meowAll(Meowable... meowables) {
    for (Meowable meowable : meowables) {
      meowable.meow();
    }
  }
}
