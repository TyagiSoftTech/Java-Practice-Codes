package p1.string;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class RemoveDuplicates {

    public static void main(String[] args) {
        List<String> list = List.of("Dinesh","Ravi","Rakesh","Ravi","Rakesh","Ravi","Raju","Aman");

        long c = list.size();
        System.out.println("Total count : "+c);

        //Total count without duplicates
        long count = list.stream().distinct().count();
        System.out.println("Total count without duplicates : "+count);

        //duplicate count and without duplicate count
        Map<String,Long> map = list.stream()
                .collect(Collectors.groupingBy(e -> e,Collectors.counting()));
        System.out.println(map);

        //only duplicate count
        Map<String, Long> counts = list.stream()
                .collect(Collectors.groupingBy(e-> e, Collectors.counting()))
                .entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue));
        System.out.println(counts);

        //duplicate counts
        Map<String,Long> maps = list.stream()
                .collect(Collectors.groupingBy(e -> e,Collectors.counting()));
        maps.forEach((name,n) -> {
            if (n > 1) {
                System.out.println(name+" : "+n);
            }
        });

        //get all records
        System.out.println(list);

        //remove duplicates
        List<String> withoutDuplicates = list.stream().distinct().toList();
        System.out.println(withoutDuplicates);
    }
}
