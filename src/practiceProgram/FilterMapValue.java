package practiceProgram;

import java.util.Map;
import java.util.stream.Collectors;

public class FilterMapValue {
    public static void main(String[] args) {
        Map<String, String> map = Map.of(
                "Mr.Y", "BJP",
                "Mr.Z", "NCP",
                "Mr.K", "Congress",
                "Mr.X", "BJP"
        );

        Map<String, Long> filteredMap = map.entrySet().stream()
                .collect(Collectors.groupingBy(Map.Entry::getValue, Collectors.counting()));
        System.out.println("Filtered Map: " + filteredMap);

    }
}
