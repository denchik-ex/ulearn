public class IntQueue {
    private static class Node {
        int value; Node next;
        Node(int value) { this.value = value; }
    }
    private Node head, tail;
    public void add(int value) {
        Node node = new Node(value);
        if (tail == null) head = tail = node;
        else { tail.next = node; tail = node; }
    }
    public int remove() {
        if (head == null) throw new IllegalStateException("Queue is empty");
        int result = head.value;
        head = head.next;
        if (head == null) tail = null;
        return result;
    }
}
