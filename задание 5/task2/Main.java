import java.util.Scanner;

public class Main {
    private static long countInversions(int[] a, int[] temp, int left, int right) {
        if (right - left <= 1) {
            return 0;
        }

        int mid = left + (right - left) / 2;

        long result = countInversions(a, temp, left, mid);
        result += countInversions(a, temp, mid, right);
        result += mergeAndCount(a, temp, left, mid, right);

        return result;
    }

    private static long mergeAndCount(
            int[] a, int[] temp, int left, int mid, int right) {

        int i = left;
        int j = mid;
        int k = left;
        long inversions = 0;

        while (i < mid && j < right) {
            if (a[i] <= a[j]) {
                // Равные элементы не образуют инверсию.
                temp[k++] = a[i++];
            } else {
                // a[j] меньше всех оставшихся элементов левой части.
                inversions += mid - i;
                temp[k++] = a[j++];
            }
        }

        while (i < mid) {
            temp[k++] = a[i++];
        }

        while (j < right) {
            temp[k++] = a[j++];
        }

        for (int p = left; p < right; p++) {
            a[p] = temp[p];
        }

        return inversions;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int[] temp = new int[n];
        System.out.println(countInversions(a, temp, 0, n));
    }
}
