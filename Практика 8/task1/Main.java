import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        if (n < 0) throw new IllegalArgumentException("n < 0");

        RequestMinHeap heap = new RequestMinHeap();
        for (int i = 0; i < n; i++) {
            heap.add(new Request(sc.nextInt(), sc.nextInt()));
        }

        StringBuilder out = new StringBuilder();
        while (!heap.isEmpty()) {
            if (out.length() > 0) out.append('\n');
            out.append(heap.removeMin());
        }
        if (out.length() > 0) System.out.println(out);
    }

    static class IntMinHeap {
        private int[] a = new int[8];
        private int size;
        void add(int x) { grow(); int i = size++; a[i] = x; up(i); }
        int peek() { check(); return a[0]; }
        int removeMin() {
            check(); int result = a[0], last = a[--size];
            if (size > 0) { a[0] = last; down(0); }
            return result;
        }
        int size() { return size; }
        boolean isEmpty() { return size == 0; }
        private void up(int i) { while (i > 0) { int p = (i - 1) / 2; if (a[p] <= a[i]) break; swap(p, i); i = p; } }
        private void down(int i) {
            while (true) {
                int l = 2 * i + 1, r = l + 1, b = i;
                if (l < size && a[l] < a[b]) b = l;
                if (r < size && a[r] < a[b]) b = r;
                if (b == i) return;
                swap(i, b); i = b;
            }
        }
        private void swap(int i, int j) { int t = a[i]; a[i] = a[j]; a[j] = t; }
        private void grow() { if (size == a.length) { int[] b = new int[a.length * 2]; System.arraycopy(a, 0, b, 0, size); a = b; } }
        private void check() { if (isEmpty()) throw new IllegalStateException("Heap is empty"); }
    }

    static class Request implements Comparable<Request> {
        final int priority, id;
        Request(int priority, int id) { this.priority = priority; this.id = id; }
        public int compareTo(Request other) {
            int c = Integer.compare(priority, other.priority);
            return c != 0 ? c : Integer.compare(id, other.id);
        }
        public String toString() { return priority + " " + id; }
    }

    static class RequestMinHeap {
        private Request[] a = new Request[8];
        private int size;
        void add(Request x) {
            if (size == a.length) { Request[] b = new Request[a.length * 2]; System.arraycopy(a, 0, b, 0, size); a = b; }
            int i = size++; a[i] = x;
            while (i > 0) { int p = (i - 1) / 2; if (a[p].compareTo(a[i]) <= 0) break; swap(i, p); i = p; }
        }
        Request removeMin() {
            if (size == 0) throw new IllegalStateException("Heap is empty");
            Request result = a[0], last = a[--size]; a[size] = null;
            if (size > 0) {
                a[0] = last; int i = 0;
                while (true) {
                    int l = 2 * i + 1, r = l + 1, b = i;
                    if (l < size && a[l].compareTo(a[b]) < 0) b = l;
                    if (r < size && a[r].compareTo(a[b]) < 0) b = r;
                    if (b == i) break;
                    swap(i, b); i = b;
                }
            }
            return result;
        }
        boolean isEmpty() { return size == 0; }
        private void swap(int i, int j) { Request t = a[i]; a[i] = a[j]; a[j] = t; }
    }
}
