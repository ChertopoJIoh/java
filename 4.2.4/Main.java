public class Main {
  public static void main(String[] args) {
    ExampleConnector connector = new ExampleConnector();
    try (Connection connection = new Connection("ermakov.edu")) {
      call(connector, connection);
    }
  }
  static void call(ExampleConnector connector, Connection connection) {
    try {
      connector.makeConnect(connection);
    } catch (ConnectionLostException | ClosedResourceException error) {
      connector.unregister();
    } catch (IllegalStateException registrationFailed) {
      // Регистрация не завершилась, снимать её не требуется.
    }
  }
}
