import java.util.Scanner;

public class Main {
    // Стабильная сортировка подсчётом по одной десятичной цифре.
    private static void countingSortByDigit(long[] a, long exp) {
        int[] count = new int[10];
        long[] output = new long[a.length];

        for (long value : a) {
            int digit = (int) ((value / exp) % 10);
            count[digit]++;
        }

        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        // Идём справа налево, чтобы сохранить стабильность сортировки.
        for (int i = a.length - 1; i >= 0; i--) {
            int digit = (int) ((a[i] / exp) % 10);
            output[--count[digit]] = a[i];
        }

        System.arraycopy(output, 0, a, 0, a.length);
    }

    // Штрихкоды — неотрицательные числа не длиннее 12 цифр.
    private static void radixSort(long[] a) {
        long exp = 1;

        for (int digitPosition = 0; digitPosition < 12; digitPosition++) {
            countingSortByDigit(a, exp);
            exp *= 10;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long[] codes = new long[n];

        for (int i = 0; i < n; i++) {
            codes[i] = sc.nextLong();
        }

        radixSort(codes);

        for (int i = 0; i < n; i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(codes[i]);
        }
        System.out.println();
    }
}
