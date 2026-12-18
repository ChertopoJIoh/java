package ru.chertopojioh.animals;

import java.util.concurrent.ThreadLocalRandom;

public class Cuckoo extends Bird {

  @Override
  public void sing() {
    int times = ThreadLocalRandom.current().nextInt(1, 11);
    System.out.println("ку-ку ".repeat(times).trim());
  }
}
