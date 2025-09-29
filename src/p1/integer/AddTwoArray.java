package p1.integer;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class AddTwoArray {
    public static void main(String[] args) {
        List<Integer> arr1 = List.of(12,11,23,34,54,54);
        List<Integer> arr2 = List.of(11,32,43,44,54,64);

        List<Integer> arr = Stream.concat(arr1.stream(),arr2.stream()).toList();

        System.out.println(arr);

        //Sorted asc order
        Integer[] sorted = arr.stream().sorted().toArray(Integer[] :: new);

        System.out.println(Arrays.toString(sorted));

        //Sorted desc order
        List<Integer> afterSorting = arr.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println(afterSorting);
    }
}
