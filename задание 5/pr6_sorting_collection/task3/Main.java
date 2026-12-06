import java.util.Scanner;

public class Main {
    private static int[] countingSort(int[] a) {
        // По условию допустимы только коды 0, 1, 2 и 3.
        int[] count = new int[4];

        for (int value : a) {
            if (value < 0 || value > 3) {
                throw new IllegalArgumentException(
                        "Код светофора должен быть от 0 до 3"
                );
            }
            count[value]++;
        }

        int[] sorted = new int[a.length];
        int position = 0;

        for (int value = 0; value < 4; value++) {
            for (int j = 0; j < count[value]; j++) {
                sorted[position++] = value;
            }
        }

        return sorted;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] codes = new int[n];

        for (int i = 0; i < n; i++) {
            codes[i] = sc.nextInt();
        }

        int[] sorted = countingSort(codes);

        for (int i = 0; i < sorted.length; i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(sorted[i]);
        }
        System.out.println();
    }
}
