public class Main {
    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(10);
        s.push(20);
        s.push(30);

        s.display();                          // 30 -> 20 -> 10
        System.out.println("peek: " + s.peek());
        System.out.println("pop: " + s.pop());
        s.display();                          // 20 -> 10
        System.out.println("size: " + s.size());
        System.out.println("isEmpty: " + s.isEmpty());

        s.pop();
        s.pop();
        System.out.println("isEmpty: " + s.isEmpty());
        s.pop();                              // Stack Underflow
    }
}
