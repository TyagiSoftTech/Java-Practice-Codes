package p1.integer;

import java.util.Arrays;

public class EvenNumber {
    public static void main(String[] args) {

        int[] arr = {2,3,5,1,4,7,8,5,45,54,98};

        // even numbers
        int[] even = Arrays.stream(arr)
                .filter(a -> a%2 == 0)
                .toArray();
        System.out.println("Even numbers : "+Arrays.toString(even));

        //odd numbers
        int[] odd = Arrays.stream(arr)
                .filter(a -> a%2 != 0)
                .toArray();
        System.out.println("Odd numbers : "+Arrays.toString(odd));
    }
}
