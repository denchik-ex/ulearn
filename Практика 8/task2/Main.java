import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String text = reader.readLine();
        String pattern = reader.readLine();
        if (text == null || pattern == null) return;

        StringBuilder out = new StringBuilder();
        for (int index : RabinKarp.findAll(text, pattern)) {
            if (out.length() > 0) out.append('\n');
            out.append(index).append(' ').append(pattern.length());
        }
        if (out.length() > 0) System.out.println(out);
    }

    static class RabinKarp {
        private static final long BASE = 31;
        private static final long MOD = 1_000_000_007L;

        static int[] findAll(String text, String pattern) {
            if (text == null || pattern == null) throw new IllegalArgumentException();
            int n = text.length(), m = pattern.length();
            if (m == 0 || m > n) return new int[0];

            long power = 1, patternHash = 0, windowHash = 0;
            for (int i = 1; i < m; i++) power = power * BASE % MOD;
            for (int i = 0; i < m; i++) {
                patternHash = (patternHash * BASE + code(pattern.charAt(i))) % MOD;
                windowHash = (windowHash * BASE + code(text.charAt(i))) % MOD;
            }

            int[] temp = new int[n - m + 1];
            int count = 0;
            for (int start = 0; start <= n - m; start++) {
                if (patternHash == windowHash && matches(text, pattern, start)) temp[count++] = start;
                if (start < n - m) {
                    long leading = code(text.charAt(start)) * power % MOD;
                    windowHash = (windowHash - leading + MOD) % MOD;
                    windowHash = (windowHash * BASE + code(text.charAt(start + m))) % MOD;
                }
            }
            int[] result = new int[count];
            System.arraycopy(temp, 0, result, 0, count);
            return result;
        }

        private static boolean matches(String text, String pattern, int start) {
            for (int j = 0; j < pattern.length(); j++) if (text.charAt(start + j) != pattern.charAt(j)) return false;
            return true;
        }
        private static int code(char c) {
            if (c < 'a' || c > 'z') throw new IllegalArgumentException("Only a-z");
            return c - 'a' + 1;
        }
    }
}
