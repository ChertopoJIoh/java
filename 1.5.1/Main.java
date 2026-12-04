public class Main {

  public static void main(String[] args) {
    Pistol pistol = new Pistol(5, 3);
    for (int i = 0; i < 5; i++) {
      pistol.shoot();
    }
  }
}
