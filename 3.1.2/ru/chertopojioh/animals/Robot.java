package ru.chertopojioh.animals;

public class Robot implements Meowable {

  private final String model;

  public Robot() {
    this("R2-Мяу");
  }

  public Robot(String model) {
    this.model = model;
  }

  @Override
  public void meow() {
    System.out.println("Робот " + model + ": мяу!");
  }
}
