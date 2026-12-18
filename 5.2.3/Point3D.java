public final class Point3D extends Point {

  private int z;

  public Point3D(int x, int y, int z) {
    super(x, y);
    this.z = z;
  }

  public int getZ() {
    return z;
  }

  public void setZ(int z) {
    this.z = z;
  }

  @Override
  public String toString() {
    return "{" + getX() + ";" + getY() + ";" + z + "}";
  }

  @Override
  public boolean equals(Object obj) {
    return obj instanceof Point3D other && super.equals(other) && z == other.z;
  }

  @Override
  public int hashCode() { return 31 * super.hashCode() + z; }

  @Override
  public Point3D clone() { return new Point3D(getX(), getY(), z); }
}
