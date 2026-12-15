public class Main {

  public static void main(String[] args) {
    Shooter first = new Shooter("Иван");
    Shooter second = new Shooter("Пётр");
    Shooter third = new Shooter("Сергей");
    second.setWeapon(new Pistol());
    MachineGun machineGun = new MachineGun(6, 3);
    machineGun.load(6);
    third.setWeapon(machineGun);

    for (Shooter shooter : new Shooter[]{first, second, third}) {
      System.out.println(shooter.getName());
      shooter.shoot();
    }
  }
}
