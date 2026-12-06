import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static void insertionSort(List<BigDecimal> bucket) {
        for (int i = 1; i < bucket.size(); i++) {
            BigDecimal current = bucket.get(i);
            int j = i - 1;

            while (j >= 0 && bucket.get(j).compareTo(current) > 0) {
                bucket.set(j + 1, bucket.get(j));
                j--;
            }

            bucket.set(j + 1, current);
        }
    }

    private static List<BigDecimal> bucketSort(List<BigDecimal> values) {
        int n = values.size();
        List<List<BigDecimal>> buckets = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            buckets.add(new ArrayList<>());
        }

        // Для x из [0, 1) индекс находится в диапазоне [0, n-1].
        for (BigDecimal value : values) {
            int index = value.multiply(BigDecimal.valueOf(n)).intValue();

            // Защита от погрешностей/некорректной границы во входе.
            if (index >= n) index = n - 1;
            if (index < 0) index = 0;

            buckets.get(index).add(value);
        }

        List<BigDecimal> result = new ArrayList<>();

        for (List<BigDecimal> bucket : buckets) {
            insertionSort(bucket);
            result.addAll(bucket);
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        List<BigDecimal> values = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            values.add(new BigDecimal(sc.next()));
        }

        List<BigDecimal> sorted = bucketSort(values);

        for (int i = 0; i < sorted.size(); i++) {
            if (i > 0) System.out.print(" ");
            // toPlainString не переводит число в экспоненциальную запись
            // и сохраняет исходное количество знаков после точки.
            System.out.print(sorted.get(i).toPlainString());
        }
        System.out.println();
    }
}
