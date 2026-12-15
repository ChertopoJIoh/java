public class Main {

  public static void singTogether(Bird... birds) {
    for (Bird bird : birds) {
      bird.sing();
    }
  }

  public static void main(String[] args) {
    singTogether(new Sparrow(), new Cuckoo(), new Parrot("Привет!"),
        new Sparrow(), new Cuckoo(), new Parrot("Доброе утро!"));
  }
}
