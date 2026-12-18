public class Main {

  public static void main(String[] args) {
    Shooter unarmed = new Shooter("Вася");
    Shooter withPistol = new Shooter("Петя");
    withPistol.setWeapon(new Pistol(5, 3));
    Shooter withMachineGun = new Shooter("Коля");
    withMachineGun.setWeapon(new MachineGun(10, 3));
    for (Shooter shooter : new Shooter[] {unarmed, withPistol, withMachineGun}) {
      System.out.println(shooter);
      shooter.shoot();
    }
  }
}
