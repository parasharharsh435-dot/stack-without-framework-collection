public class Stack {
     Node top;
     int size;

    public void push(int data) {
        Node node = new Node(data);
        node.next = top;
        top = node;
        size++;
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }
        int value = top.data;
        top = top.next;
        size--;
        return value;
    }

    public int peek() {
        return isEmpty() ? -1 : top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }

    public void display() {
        for (Node n = top; n != null; n = n.next) {
            System.out.print(n.data + (n.next != null ? " -> " : "\n"));
        }
    }

    // Challenge 4: slow moves 1 step, fast moves 2 steps
    public int findMiddle() {
        if (isEmpty()) return -1;
        Node slow = top, fast = top;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow.data;
    }
}
