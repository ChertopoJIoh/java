public class Main {

  public static void makeMeow(Meowable... cats) {
    for (Meowable cat : cats) {
      cat.meow();
    }
  }

  public static void main(String[] args) {
    makeMeow(new Cat("Барсик"), new Cat("Мурка"), new ToyCat());
  }
}
