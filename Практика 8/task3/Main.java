import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int q = sc.nextInt();
        sc.nextLine();
        if (q < 0) { System.out.println("ERROR"); return; }

        StringHashTable table = new StringHashTable();
        for (int i = 0; i < q; i++) {
            if (!sc.hasNextLine()) { System.out.println("ERROR"); continue; }
            String line = sc.nextLine().trim();
            if (line.isEmpty()) { System.out.println("ERROR"); continue; }
            String[] parts = line.split("\\s+");
            String command = parts[0].toUpperCase(Locale.ROOT);
            try {
                switch (command) {
                    case "PUT":
                        if (parts.length != 3) { System.out.println("ERROR"); break; }
                        table.put(parts[1], parts[2]); System.out.println("OK"); break;
                    case "GET":
                        if (parts.length != 2) { System.out.println("ERROR"); break; }
                        String value = table.get(parts[1]); System.out.println(value == null ? "NOT FOUND" : value); break;
                    case "REMOVE":
                        if (parts.length != 2) { System.out.println("ERROR"); break; }
                        System.out.println(table.remove(parts[1]) ? "OK" : "NOT FOUND"); break;
                    case "HAS":
                        if (parts.length != 2) { System.out.println("ERROR"); break; }
                        System.out.println(table.containsKey(parts[1]) ? "YES" : "NO"); break;
                    case "SIZE":
                        if (parts.length != 1) { System.out.println("ERROR"); break; }
                        System.out.println(table.size()); break;
                    default: System.out.println("ERROR");
                }
            } catch (IllegalArgumentException e) { System.out.println("ERROR"); }
        }
    }

    static class StringHashTable {
        private static class Node {
            String key, value; Node next;
            Node(String key, String value, Node next) { this.key = key; this.value = value; this.next = next; }
        }
        private Node[] buckets = new Node[8];
        private int size;

        void put(String key, String value) {
            validate(key); validate(value);
            int index = index(key, buckets.length);
            for (Node node = buckets[index]; node != null; node = node.next) {
                if (node.key.equals(key)) { node.value = value; return; }
            }
            buckets[index] = new Node(key, value, buckets[index]);
            size++;
            if ((double) size / buckets.length > 0.75) resize();
        }
        String get(String key) { validate(key); Node node = find(key); return node == null ? null : node.value; }
        boolean containsKey(String key) { validate(key); return find(key) != null; }
        boolean remove(String key) {
            validate(key);
            int index = index(key, buckets.length);
            Node previous = null, current = buckets[index];
            while (current != null) {
                if (current.key.equals(key)) {
                    if (previous == null) buckets[index] = current.next;
                    else previous.next = current.next;
                    size--; return true;
                }
                previous = current; current = current.next;
            }
            return false;
        }
        int size() { return size; }
        private Node find(String key) {
            for (Node node = buckets[index(key, buckets.length)]; node != null; node = node.next)
                if (node.key.equals(key)) return node;
            return null;
        }
        private void resize() {
            Node[] old = buckets; buckets = new Node[old.length * 2];
            for (Node head : old) {
                Node node = head;
                while (node != null) {
                    Node next = node.next; int index = index(node.key, buckets.length);
                    node.next = buckets[index]; buckets[index] = node; node = next;
                }
            }
        }
        private static int index(String key, int capacity) { return Math.floorMod(hash(key), capacity); }
        private static int hash(String key) { int hash = 0; for (int i = 0; i < key.length(); i++) hash = 31 * hash + key.charAt(i); return hash; }
        private static void validate(String value) {
            if (value == null || value.isEmpty()) throw new IllegalArgumentException();
            for (int i = 0; i < value.length(); i++) if (Character.isWhitespace(value.charAt(i))) throw new IllegalArgumentException();
        }
    }
}
