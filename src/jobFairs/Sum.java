package jobFairs;

import java.util.Arrays;
import java.util.List;

public class Sum {
    public static void main(String[] args) {
        int[] list = {1, 2, 3, 4, 5, 6};

        // count, sum, average, min, max and output in single list
        int sum = Arrays.stream(list).sum();
        long count = Arrays.stream(list).count();
        double average = Arrays.stream(list).average().orElse(0.0);
        int min = Arrays.stream(list).min().orElse(Integer.MAX_VALUE);
        int max = Arrays.stream(list).max().orElse(Integer.MIN_VALUE);

        List<Number> results = Arrays.asList(count, sum, average, min, max);
        System.out.println("results: " + results);
    }
}
