package ru.chertopojioh.equipment;

public class MachineGun extends Pistol {

  private final int fireRate;

  public MachineGun() {
    this(30, 30);
  }

  public MachineGun(int maxAmmo) {
    this(maxAmmo, Math.max(1, maxAmmo / 2));
  }

  public MachineGun(int maxAmmo, int fireRate) {
    super(maxAmmo);
    if (fireRate <= 0) {
      throw new IllegalArgumentException("Скорострельность должна быть положительной: " + fireRate);
    }
    this.fireRate = fireRate;
  }

  public int getFireRate() {
    return fireRate;
  }

  @Override
  public void shoot() {
    shoot(1);
  }

  public void shoot(int seconds) {
    if (seconds < 0) {
      throw new IllegalArgumentException("Время стрельбы не может быть отрицательным: " + seconds);
    }
    for (int i = 0; i < seconds * fireRate; i++) {
      super.shoot();
    }
  }
}
