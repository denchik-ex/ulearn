import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LinkedEventQueueTest {
    @Test void startsEmpty() {
        LinkedEventQueue q = new LinkedEventQueue();
        assertTrue(q.isEmpty());
        assertEquals(0, q.size());
    }

    @Test void emptyReadAndRemovalThrow() {
        LinkedEventQueue q = new LinkedEventQueue();
        assertThrows(IllegalStateException.class, q::front);
        assertThrows(IllegalStateException.class, q::dequeue);
    }

    @Test void fifoOrderAndBothFieldsArePreserved() {
        LinkedEventQueue q = new LinkedEventQueue();
        q.enqueue(12, 1001);
        q.enqueue(25, 1002);
        q.enqueue(40, 1003);
        assertEquals(new Event(12, 1001), q.front());
        assertEquals(new Event(12, 1001), q.dequeue());
        assertEquals(new Event(25, 1002), q.dequeue());
        assertEquals(new Event(40, 1003), q.dequeue());
        assertTrue(q.isEmpty());
        assertEquals(0, q.size());
    }

    @Test void removingLastNodeResetsBothEnds() {
        LinkedEventQueue q = new LinkedEventQueue();
        q.enqueue(7, 77);
        assertEquals(new Event(7, 77), q.dequeue());
        assertTrue(q.isEmpty());
        q.enqueue(8, 88);
        assertEquals(new Event(8, 88), q.front());
        assertEquals(new Event(8, 88), q.dequeue());
    }

    @Test void frontDoesNotRemove() {
        LinkedEventQueue q = new LinkedEventQueue();
        q.enqueue(3, 30);
        assertEquals(new Event(3, 30), q.front());
        assertEquals(1, q.size());
    }
}
