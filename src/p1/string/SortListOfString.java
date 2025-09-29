package p1.string;

import java.util.Arrays;
import java.util.Comparator;

public class SortListOfString {
    public static void main(String[] args) {
        String[] arr = {"banana", "apple", "orange", "grape", "kiwi"};
        // Using Java Streams to sort the array of strings in length order
        String[] sortedArr = Arrays.stream(arr)
                .sorted(Comparator.comparingInt(String::length))
                .toArray(String[]::new);
        System.out.println(Arrays.toString(sortedArr));

        // Find Max and Min length strings
        String max = Arrays.stream(arr).max(Comparator.comparingInt(String::length)).orElse(null);
        String min = Arrays.stream(arr).min(Comparator.comparingInt(String::length)).orElse(null);
        System.out.println("Max length string: " + max);
        System.out.println("Min length string: " + min);


    }
}
