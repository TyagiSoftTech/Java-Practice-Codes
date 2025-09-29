package p1.integer;

import java.util.List;

public class FindAllPairs {
    public static void main(String[] args) {
        List<Integer> lists = List.of(2,5,3,6,8,1,9,4);
        int target = 10;

        List<List<Integer>> list = lists.stream()
                .flatMap(i -> lists.stream()
                        .filter(j -> i < j && i+j == target)
                        .map(j -> List.of(i,j)))
                .toList();
        System.out.println(list);
    }
}
