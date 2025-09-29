package practice19_09_2025;

import java.util.Arrays;
import java.util.Objects;

public class RemoveDuplicates {
    public static void main(String[] args) {
        Integer[] nums = {0, 0, 3, 3, 5, 6};

        // Remove duplicates using a stream
        var removeDuplicate = Arrays.stream(nums).distinct();
        System.out.println("Find array without duplicates: "+ Arrays.toString(removeDuplicate.toArray()));
        // Remove duplicates using without a stream
        System.out.println("Find array without duplicates: "+ removeDuplicates(nums));
    }

    private static StringBuilder removeDuplicates(Integer[] nums) {
        StringBuilder number = new StringBuilder();
        Integer n = 0;
        for (Integer num : nums){
            if (!Objects.equals(num, n)){
                n = num;
                number.append(" ").append(num);
            }
        }
        return number;
    }
}
