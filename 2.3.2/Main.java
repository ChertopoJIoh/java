public class Main {

  public static void main(String[] args) {
    Bird[] birds = {
        new Sparrow(), new Cuckoo(), new Parrot("Привет, я попугай"), new Sparrow()
    };
    singAll(birds);
  }

  private static void singAll(Bird... birds) {
    for (Bird bird : birds) {
      bird.sing();
    }
  }
}
