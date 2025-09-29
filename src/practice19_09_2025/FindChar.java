package practice19_09_2025;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindChar {
    public static void main(String[] args) {
        String str = "swiss";

        //Find first non-repeatable char
        var s = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .filter(a -> a.getValue()==1)
                .map(Map.Entry::getKey)
                .findFirst();

        System.out.println("Find first non-repeatable char : " + s);

        //Find second non-repeatable char
        var st = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet()
                .stream()
                .filter(c-> c.getValue()==1)
                .map(Map.Entry::getKey)
                .skip(1)
                .findFirst();
        System.out.println("Find second non-repeatable char: " + st);
    }
}
