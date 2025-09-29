package practice19_09_2025;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;

public class FindSecondLargestElement {
    public static void main(String[] args) {
        Integer[] numbs = {90,90,90,90,90};
        //Find the Second-Largest Element using for loop
        System.out.println("Find the Second-Largest Element: " + secondLargestElement(numbs));

        //Find the Second-Largest Element using to stream
        Optional<Integer> first = Arrays.stream(numbs)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();
        if (first.isPresent()) {
            System.out.println("Find the Second-Largest Element: " + first.get());
        } else {
            System.out.println("Find the Second-Largest Element: " + -1);
        }
    }

    public static Integer secondLargestElement(Integer[] numbs) {
        int highest = 0;
        int secondLargest = 0;
        for(int num : numbs){
            if(num != highest){
                if(num > highest) {
                    secondLargest = highest;
                    highest = num;
                } else if(num > secondLargest){
                    secondLargest = num;
                }
            } else if (numbs.length == 1 || secondLargest < 1) {
                secondLargest = -1;
            }
        }
    return secondLargest;
    }

}
