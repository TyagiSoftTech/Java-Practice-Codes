package practice19_09_2025;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindFirstCharWithoutRepeatable {
    public static void main(String[] args) {
        String str = "swiss";

        // Find first char without repeatable
        var c = str.chars()
                .mapToObj(a -> (char) a)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream()
                .filter(b -> b.getValue() == 1)
                .findFirst()
                .map(Map.Entry::getKey);

        System.out.println("Find first char without repeatable : " + c);

        // Find reverse string
        var s = new StringBuffer(Arrays.toString(str.split(" "))).reverse();
        System.out.println(s);


    }
}
