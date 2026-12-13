public class LinkedEventQueue {
    private static final class Node {
        private final Event value;
        private Node next;
        private Node(Event value) { this.value = value; }
    }

    private Node head;
    private Node tail;
    private int size;

    public void enqueue(int time, int id) {
        Node node = new Node(new Event(time, id));
        if (tail == null) {
            head = tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    public Event dequeue() {
        ensureNotEmpty();
        Event result = head.value;
        head = head.next;
        size--;
        if (head == null) tail = null;
        return result;
    }

    public Event front() {
        ensureNotEmpty();
        return head.value;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    private void ensureNotEmpty() {
        if (isEmpty()) throw new IllegalStateException("Queue is empty");
    }
}
