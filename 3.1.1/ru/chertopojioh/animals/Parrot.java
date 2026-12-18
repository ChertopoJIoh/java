package ru.chertopojioh.animals;

import java.util.concurrent.ThreadLocalRandom;

public class Parrot extends Bird {

  private final String text;

  public Parrot(String text) {
    if (text == null || text.isEmpty()) {
      throw new IllegalArgumentException("Попугаю нужен непустой текст");
    }
    this.text = text;
  }

  @Override
  public void sing() {
    int length = ThreadLocalRandom.current().nextInt(1, text.length() + 1);
    System.out.println(text.substring(0, length));
  }
}
