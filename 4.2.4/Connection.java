import java.util.concurrent.ThreadLocalRandom;

public class Connection implements AutoCloseable {
  private final String address;
  private boolean closed;

  public Connection(String address) { this.address = address; }

  public String nextString() throws ConnectionLostException {
    if (closed) throw new ClosedResourceException();
    if (ThreadLocalRandom.current().nextBoolean()) throw new ConnectionLostException(address);
    return "test connection";
  }

  @Override
  public void close() { closed = true; }
}
