public class Main {
  public static void main(String[] args) {
    Stack<String> stack = new Stack<>();
    stack.push("a");
    stack.push("b");
    System.out.println(stack.peek());
    System.out.println(stack.pop());
    System.out.println(stack.pop());
  }

}
