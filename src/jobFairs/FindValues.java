package jobFairs;

import java.util.List;

public class FindValues {

    private static List<Integer> getList(List<Integer> list){

        int count, sum, min, max, average;
        count = list.size();
        sum = list.stream().mapToInt(Integer::intValue).sum();
        min = list.stream().mapToInt(Integer::intValue).min().orElse(Integer.MAX_VALUE);
        max = list.stream().mapToInt(Integer::intValue).max().orElse(Integer.MIN_VALUE);
        average = (int) list.stream().mapToInt(Integer::intValue).average().orElse(0.0);
        return List.of(count, sum, average, min, max);
    }


    public static void main(String[] args) {

        List<Integer> list = List.of(12, 21, 22, 43, 34, 32, 23, 22, 11, 54, 45, 54, 67, 87, 78, 98);

        System.out.println("List: " + getList(list));
    }
}
