package ru.chertopojioh.equipment;

public class Pistol extends Weapon {

  private final int maxAmmo;

  public Pistol() {
    this(5, 5);
  }

  public Pistol(int maxAmmo) {
    this(maxAmmo, 0);
  }

  public Pistol(int maxAmmo, int ammo) {
    super(ammo);
    if (maxAmmo <= 0 || ammo > maxAmmo) {
      throw new IllegalArgumentException("Некорректная вместимость: " + maxAmmo);
    }
    this.maxAmmo = maxAmmo;
  }

  public int getMaxAmmo() {
    return maxAmmo;
  }

  public boolean isLoaded() {
    return ammo() > 0;
  }

  @Override
  public void shoot() {
    System.out.println(getAmmo() ? "Бах!" : "Клац!");
  }

  @Override
  public int load(int count) {
    if (count < 0) {
      throw new IllegalArgumentException("Нельзя зарядить отрицательное число патронов: " + count);
    }
    int accepted = Math.min(count, maxAmmo - ammo());
    super.load(accepted);
    return count - accepted;
  }

  public int unload() {
    int count = 0;
    while (getAmmo()) {
      count++;
    }
    return count;
  }
}
