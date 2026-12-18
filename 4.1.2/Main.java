public class Main {
  public static void main(String[] args) {
    Exception cause = new java.io.IOException("timeout");
    System.out.println(new ConnectionLostException("Disconnected", cause).getCause());
  }

}
