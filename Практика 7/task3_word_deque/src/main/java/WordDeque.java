public class WordDeque {
    public static final int CAPACITY = 500;
    private final String[] data = new String[CAPACITY];
    private int head = 0;
    private int size = 0;

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public void addFirst(String word) {
        validateWord(word); ensureNotFull();
        head = (head - 1 + CAPACITY) % CAPACITY;
        data[head] = word; size++;
    }

    public void addLast(String word) {
        validateWord(word); ensureNotFull();
        data[(head + size) % CAPACITY] = word; size++;
    }

    public String removeFirst() {
        ensureNotEmpty();
        String result = data[head];
        data[head] = null;
        head = (head + 1) % CAPACITY;
        size--;
        if (size == 0) head = 0;
        return result;
    }

    public String removeLast() {
        ensureNotEmpty();
        int index = (head + size - 1) % CAPACITY;
        String result = data[index];
        data[index] = null; size--;
        if (size == 0) head = 0;
        return result;
    }

    public String first() { ensureNotEmpty(); return data[head]; }
    public String last() {
        ensureNotEmpty();
        return data[(head + size - 1) % CAPACITY];
    }

    private void ensureNotEmpty() {
        if (isEmpty()) throw new IllegalStateException("Deque is empty");
    }
    private void ensureNotFull() {
        if (size == CAPACITY) throw new IllegalStateException("Deque is full");
    }
    private static void validateWord(String word) {
        if (word == null || word.isEmpty())
            throw new IllegalArgumentException("Expected one word");
        for (int i = 0; i < word.length(); i++)
            if (Character.isWhitespace(word.charAt(i)))
                throw new IllegalArgumentException("Expected one word");
    }
}
