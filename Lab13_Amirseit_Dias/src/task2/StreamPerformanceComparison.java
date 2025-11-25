import java.util.*;
import java.util.stream.*;
public class StreamPerformanceComparison {
    private static final int DATA_SIZE = 5_000_000; // уменьшено, чтобы запускилось быстрее
    public static void main(String[] args) {
        List<Integer> numbers = IntStream.rangeClosed(1, DATA_SIZE).boxed().collect(Collectors.toList());
        System.out.println("Размер данных: " + numbers.size());
        System.out.println("Ядер: " + Runtime.getRuntime().availableProcessors());

        // Фильтрация чётных
        long t1 = System.currentTimeMillis();
        long cnt1 = numbers.stream().filter(n -> n % 2 == 0).count();
        long seqTime = System.currentTimeMillis() - t1;

        long t2 = System.currentTimeMillis();
        long cnt2 = numbers.parallelStream().filter(n -> n % 2 == 0).count();
        long parTime = System.currentTimeMillis() - t2;

        System.out.println("\n--- Фильтрация чётных чисел ---");
        System.out.println("Последовательно: " + cnt1 + " элем., время " + seqTime + " ms");
        System.out.println("Параллельно : " + cnt2 + " элем., время " + parTime + " ms");
        if (parTime>0) System.out.printf("Ускорение: %.2fx\n", (double)seqTime / parTime);

        // Возведение в квадрат и суммирование (reduce)
        t1 = System.currentTimeMillis();
        long sum1 = numbers.stream().mapToLong(n -> 1L * n * n).sum();
        seqTime = System.currentTimeMillis() - t1;
        t2 = System.currentTimeMillis();
        long sum2 = numbers.parallelStream().mapToLong(n -> 1L * n * n).sum();
        parTime = System.currentTimeMillis() - t2;

        System.out.println("\n--- Сумма квадратов ---");
        System.out.println("Последовательно время " + seqTime + " ms, сумма (часть): " + Long.toString(sum1).substring(0,10) + "...");
        System.out.println("Параллельно   время " + parTime + " ms, сумма (часть): " + Long.toString(sum2).substring(0,10) + "...");
        if (parTime>0) System.out.printf("Ускорение: %.2fx\n", (double)seqTime / parTime);

        // Поиск простых чисел (1..100000)
        int limit = 100_000;
        t1 = System.currentTimeMillis();
        long primes1 = IntStream.rangeClosed(2, limit).filter(StreamPerformanceComparison::isPrime).count();
        seqTime = System.currentTimeMillis() - t1;
        t2 = System.currentTimeMillis();
        long primes2 = IntStream.rangeClosed(2, limit).parallel().filter(StreamPerformanceComparison::isPrime).count();
        parTime = System.currentTimeMillis() - t2;

        System.out.println("\n--- Поиск простых (1.." + limit + ") ---");
        System.out.println("Последовательно: " + primes1 + " простых, время " + seqTime + " ms");
        System.out.println("Параллельно   : " + primes2 + " простых, время " + parTime + " ms");
        if (parTime>0) System.out.printf("Ускорение: %.2fx\n", (double)seqTime / parTime);
    }

    private static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i*i <= n; i++) if (n % i == 0) return false;
        return true;
    }
}