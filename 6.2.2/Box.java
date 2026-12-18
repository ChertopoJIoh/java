import java.util.Objects;

public class Box<T> {
  private T value;

  public boolean isFull() { return value != null; }

  public void put(T item) {
    if (isFull()) throw new IllegalStateException("Коробка заполнена");
    value = Objects.requireNonNull(item);
  }

  public T take() {
    T item = value;
    value = null;
    return item;
  }
  public T peek() { return value; }
}
