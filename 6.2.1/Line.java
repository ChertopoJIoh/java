import java.util.Objects;

public class Line<T extends Point> {
  private T start;
  private T end;

  public Line(T start, T end) {
    setStart(start);
    setEnd(end);
  }

  public T getStart() { return copy(start); }
  public T getEnd() { return copy(end); }
  public void setStart(T start) { this.start = copy(start); }
  public void setEnd(T end) { this.end = copy(end); }

  public double getLength() {
    if (start instanceof Point3D a && end instanceof Point3D b) {
      return Math.hypot(a.distanceTo(b), (double) a.getZ() - b.getZ());
    }
    return start.distanceTo(end);
  }

  @SuppressWarnings("unchecked")
  private static <P extends Point> P copy(P point) {
    // Both permitted point classes create a copy of their own concrete type.
    return (P) Objects.requireNonNull(point).clone();
  }

  @Override
  public boolean equals(Object obj) {
    if (!(obj instanceof Line<?> other)) return false;
    return start.equals(other.start) && end.equals(other.end)
        || start.equals(other.end) && end.equals(other.start);
  }

  @Override
  public int hashCode() { return start.hashCode() + end.hashCode(); }

  @Override
  public String toString() { return start + " — " + end; }
}
