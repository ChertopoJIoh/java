public final class Demo {

  private Demo() {}

  public static void attempt(Runnable action) {
    try {
      action.run();
    } catch (RuntimeException e) {
      System.out.println("Ошибка " + e.getClass().getSimpleName() + ": " + e.getMessage());
    }
  }
}
