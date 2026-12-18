public class Main {

  public static void main(String[] args) {
    Bird[] birds = {new Sparrow(), new Cuckoo(), new Parrot("Привет, я попугай")};
    for (int i = 0; i < 2; i++) {
      for (Bird bird : birds) {
        bird.sing();
      }
    }
  }
}
