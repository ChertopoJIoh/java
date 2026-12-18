public class Main {
  public static void main(String[] args) {
    try (Connection connection = new Connection("ermakov.edu")) {
      System.out.println(connection.nextString());
    } catch (ConnectionLostException error) {
      System.out.println("Потеря связи: " + error.getMessage());
    }
  }

}
