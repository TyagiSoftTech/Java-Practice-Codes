package practice19_09_2025;

import java.util.Arrays;
import java.util.OptionalInt;

public class FindLargestElement {
    public static void main(String[] args) {
        int[] arr = {1,3,2,5,67,3,43,23,78,98,98};

        //Find the largest element using for loop
        System.out.println("Find Largest element: "+findLargestElement(arr));

        //Find the largest element using stream
        var max = Arrays.stream(arr).distinct().max();
        System.out.println("Find the Largest element: "+max);

        //Find the lowest element using stream
        var min = Arrays.stream(arr).distinct().min();
        System.out.println("Find the Lowest element: "+min);
    }

    private static int findLargestElement(int[] arr) {

        int max = 0;
        for (int num : arr){
            if (max <= num){
                max = num;
            }
        }
        return max;
    }


}
