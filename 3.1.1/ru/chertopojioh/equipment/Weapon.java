package ru.chertopojioh.equipment;

public abstract class Weapon {

  private int ammo;

  public Weapon(int ammo) {
    if (ammo < 0) {
      throw new IllegalArgumentException("Количество патронов не может быть отрицательным");
    }
    this.ammo = ammo;
  }

  public abstract void shoot();

  public int ammo() {
    return ammo;
  }

  public boolean getAmmo() {
    if (ammo == 0) {
      return false;
    }
    ammo--;
    return true;
  }

  public int load(int count) {
    if (count < 0) {
      throw new IllegalArgumentException("Количество патронов не может быть отрицательным");
    }
    ammo += count;
    return 0;
  }
}
