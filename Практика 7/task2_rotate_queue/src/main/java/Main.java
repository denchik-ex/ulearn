import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        if (n < 0 || k < 0 || k > n)
            throw new IllegalArgumentException("Expected 0 <= k <= n");

        IntQueue q = new IntQueue();
        for (int i = 0; i < n; i++) q.add(sc.nextInt());

        for (int i = 0; i < k; i++) q.add(q.remove());

        StringBuilder out = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) out.append(' ');
            out.append(q.remove());
        }
        System.out.println(out);
    }
}
