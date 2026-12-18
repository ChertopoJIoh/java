public class Main {

  private record Border(String color, String shape) implements Trait {
    @Override
    public String describe() {
      return "ободок " + color + " в форме " + shape;
    }
  }

  public static void main(String[] args) {
    System.out.println(new Dot(new Traits.Position1(3), new Traits.Color("красный")));
    System.out.println(new Dot(new Traits.Position3(4, 2, 5), new Traits.Size(20)));
    System.out.println(new Dot(
        new Traits.Position2(7, 7), new Traits.Color("желтый"), new Border("красный", "котенок")));
  }
}
