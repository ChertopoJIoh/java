public class Main {
  public static void main(String[] args) {
    readData();
  }
  static void readData() {
    try (Connection connection = new Connection("ermakov.edu")) {
      for (int i = 0; i < 10; i++) {
        try {
          System.out.println(connection.nextString());
        } catch (ConnectionLostException error) {
          System.out.println("Потеря связи: " + error.getMessage());
        }
      }
    }
  }
}
