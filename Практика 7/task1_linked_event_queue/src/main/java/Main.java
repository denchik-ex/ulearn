public class Main {
    public static void main(String[] args) {
        LinkedEventQueue q = new LinkedEventQueue();
        q.enqueue(10, 101);
        q.enqueue(20, 202);
        System.out.println(q.front());
        System.out.println(q.dequeue());
        System.out.println(q.front());
        System.out.println(q.size());
        System.out.println(q.isEmpty());
    }
}
