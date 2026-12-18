public class Main {

  public static void main(String[] args) {
    Pistol pistol = new Pistol(7);
    pistol.load(3);
    for (int i = 0; i < 5; i++) {
      pistol.shoot();
    }
    int surplus = pistol.load(8);
    pistol.shoot();
    pistol.shoot();
    int returned = pistol.unload();
    pistol.shoot();
    System.out.println("Вместимость: " + pistol.getMaxAmmo() + ", заряжен: " + pistol.isLoaded());
    System.out.println("Лишних при зарядке вернули: " + surplus);
    System.out.println("При разрядке вернули: " + returned);
    Demo.attempt(() -> pistol.load(-1));
  }
}
