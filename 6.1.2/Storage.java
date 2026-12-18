public final class Storage<T> {
  private final T value;

  public Storage(T value) { this.value = value; }

  public T getOrElse(T fallback) {
    return value == null ? java.util.Objects.requireNonNull(fallback) : value;
  }
}
