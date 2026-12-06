import java.util.Arrays;
import java.util.Scanner;

public class Main {
    private static class Interval {
        int left;
        int right;

        Interval(int left, int right) {
            this.left = left;
            this.right = right;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Interval[] intervals = new Interval[n];

        for (int i = 0; i < n; i++) {
            int left = sc.nextInt();
            int right = sc.nextInt();
            intervals[i] = new Interval(left, right);
        }

        Arrays.sort(intervals, (a, b) -> {
            int byLeft = Integer.compare(a.left, b.left);
            if (byLeft != 0) return byLeft;
            return Integer.compare(a.right, b.right);
        });

        Interval[] merged = new Interval[n];
        int size = 0;

        for (Interval current : intervals) {
            if (size == 0 || current.left > merged[size - 1].right) {
                merged[size++] = new Interval(current.left, current.right);
            } else {
                // Границы пересекаются или касаются: объединяем.
                merged[size - 1].right =
                        Math.max(merged[size - 1].right, current.right);
            }
        }

        System.out.println(size);
        for (int i = 0; i < size; i++) {
            System.out.println(merged[i].left + " " + merged[i].right);
        }
    }
}
