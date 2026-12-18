package ru.chertopojioh.geometry;

public final class Traits {

  private Traits() {}

  public record Position1(int x) implements Trait {
    @Override
    public String describe() {
      return "координата " + x;
    }
  }

  public record Position2(int x, int y) implements Trait {
    @Override
    public String describe() {
      return "координаты {" + x + ";" + y + "}";
    }
  }

  public record Position3(int x, int y, int z) implements Trait {
    @Override
    public String describe() {
      return "координаты {" + x + ";" + y + ";" + z + "}";
    }
  }

  public record Color(String value) implements Trait {
    @Override
    public String describe() {
      return "цвет " + value;
    }
  }

  public record Size(Number value) implements Trait {
    @Override
    public String describe() {
      return "размер " + value;
    }
  }
}
