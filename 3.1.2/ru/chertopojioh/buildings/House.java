package ru.chertopojioh.buildings;

public class House {

  private final int floors;

  public House(int floors) {
    if (floors <= 0) {
      throw new IllegalArgumentException("Количество этажей должно быть положительным: " + floors);
    }
    this.floors = floors;
  }

  @Override
  public String toString() {
    boolean single = floors % 10 == 1 && floors % 100 != 11;
    return "дом с " + floors + (single ? " этажом" : " этажами");
  }
}
