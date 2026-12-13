import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        WordDeque deque = new WordDeque();
        String line;

        while ((line = reader.readLine()) != null) {
            String trimmed = line.trim();
            if (trimmed.isEmpty()) continue;

            String[] parts = trimmed.split("\\s+");
            String command = parts[0].toUpperCase(Locale.ROOT);

            if (command.equals("EXIT")) {
                if (parts.length == 1) break;
                System.out.println("ERROR");
                continue;
            }

            try {
                switch (command) {
                    case "ADD_FIRST":
                        if (parts.length != 2) { System.out.println("ERROR"); break; }
                        deque.addFirst(parts[1]); break;
                    case "ADD_LAST":
                        if (parts.length != 2) { System.out.println("ERROR"); break; }
                        deque.addLast(parts[1]); break;
                    case "REMOVE_FIRST":
                        if (parts.length != 1) { System.out.println("ERROR"); break; }
                        System.out.println(deque.removeFirst()); break;
                    case "REMOVE_LAST":
                        if (parts.length != 1) { System.out.println("ERROR"); break; }
                        System.out.println(deque.removeLast()); break;
                    case "FIRST":
                        if (parts.length != 1) { System.out.println("ERROR"); break; }
                        System.out.println(deque.first()); break;
                    case "LAST":
                        if (parts.length != 1) { System.out.println("ERROR"); break; }
                        System.out.println(deque.last()); break;
                    case "SIZE":
                        if (parts.length != 1) { System.out.println("ERROR"); break; }
                        System.out.println(deque.size()); break;
                    case "EMPTY":
                        if (parts.length != 1) { System.out.println("ERROR"); break; }
                        System.out.println(deque.isEmpty() ? "YES" : "NO"); break;
                    default:
                        System.out.println("ERROR");
                }
            } catch (IllegalStateException | IllegalArgumentException ex) {
                System.out.println("ERROR");
            }
        }
    }
}
