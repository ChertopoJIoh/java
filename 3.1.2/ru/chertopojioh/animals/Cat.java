package ru.chertopojioh.animals;

import java.util.Collections;

public class Cat implements Meowable {

  private final String name;

  public Cat(String name) {
    this.name = name;
  }

  public void meow() {
    meow(1);
  }

  public void meow(int times) {
    if (times <= 0) {
      throw new IllegalArgumentException("Количество мяуканий должно быть положительным: " + times);
    }
    System.out.println(name + ": " + String.join("-", Collections.nCopies(times, "мяу")) + "!");
  }

  @Override
  public String toString() {
    return "кот: " + name;
  }
}
