package p1.integer;

import java.util.Arrays;

public class FindSumOfSquare {
    public static void main(String[] args) {
        int[] list = {1,2,3,4,5,6};

        int sum = Arrays.stream(list).map(n -> n*n).sum();

        System.out.println("Sum of square : "+sum);
    }
}
