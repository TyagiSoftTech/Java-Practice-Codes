package practiceProgram;

import java.util.Arrays;
import java.util.Collections;
import java.util.OptionalInt;

public class SecondHighestNumber {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 45, 56, 87, 87, 45};

        //Using for loop
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > max) {
                secondMax = max;
                max = num;
            } else if (num > secondMax && num < max) {
                secondMax = num;
            }
        }
        System.out.println("Second Highest Number: "+secondMax);

        //Using stream
        OptionalInt secondHighest = Arrays.stream(arr)
                .boxed()
                .sorted(Collections.reverseOrder())
                .distinct()
                .skip(1)
                .mapToInt(Integer::intValue)
                .findFirst();
        System.out.println(secondHighest);
    }
}
