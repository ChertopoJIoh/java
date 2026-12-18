public class Main {

  public static void main(String[] args) {
    Weapon pistol = new Pistol(3);
    pistol.load(2);
    for (int i = 0; i < 3; i++) {
      pistol.shoot();
    }
    Weapon gun = new MachineGun(6, 2);
    gun.load(6);
    gun.shoot();
    System.out.println("Патронов: пистолет " + pistol.ammo() + ", автомат " + gun.ammo());
  }
}
