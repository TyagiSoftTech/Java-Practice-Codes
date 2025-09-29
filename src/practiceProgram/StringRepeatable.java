package practiceProgram;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

public class StringRepeatable {
    public static void main(String[] args) {
        String input = "Java Articles are Awesome";

        Set<Character> seen = new HashSet<>();

        Optional<Character> repeatable = input.chars()
                .mapToObj(c -> (char)c)
                .filter(c -> c != ' ')
                .filter(c -> !seen.add(c))
                .findFirst();
        System.out.println(repeatable);
    }
}
