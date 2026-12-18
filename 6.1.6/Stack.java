import java.util.ArrayDeque;
import java.util.Deque;

public class Stack<T> {
  private final Deque<T> values = new ArrayDeque<>();
  public void push(T value) { values.addFirst(value); }
  public T pop() { return values.removeFirst(); }
  public T peek() { return values.getFirst(); }
}
