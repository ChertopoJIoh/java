import java.lang.reflect.Modifier;
import java.util.Arrays;

public class Main {

  public static void main(String[] args) {
    MachineGun gun = new MachineGun(10, 3);
    gun.load(10);
    gun.shoot();
    gun.shoot(2);
    gun.shoot(1);
    MachineGun byDefault = new MachineGun();
    MachineGun half = new MachineGun(20);
    System.out.println("По умолчанию: обойма " + byDefault.getMaxAmmo()
        + ", скорострельность " + byDefault.getFireRate());
    System.out.println("На 20 патронов: скорострельность " + half.getFireRate());
  }
}
