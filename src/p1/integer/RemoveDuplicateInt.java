package p1.integer;

import java.util.List;

public class RemoveDuplicateInt {

    public static void main(String[] args) {
        List<Integer> list = List.of(12,21,22,43,34,32,23,22,11,54,45,54,67,87,78,98);

        //total count
        System.out.println(list.size());

        //remove duplicate
        List<Integer> lists = list.stream().distinct().toList();
        System.out.println(lists);
        System.out.println(lists.size());
    }
}
