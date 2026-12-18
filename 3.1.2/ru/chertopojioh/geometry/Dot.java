package ru.chertopojioh.geometry;

import java.util.List;
import java.util.stream.Collectors;

public class Dot {

  private final List<Trait> traits;

  public Dot(Trait... traits) {
    this.traits = List.of(traits);
  }

  public List<Trait> getTraits() {
    return traits;
  }

  @Override
  public String toString() {
    return "Точка " + traits.stream()
        .map(Trait::describe)
        .collect(Collectors.joining(", ", "(", ")"));
  }
}
