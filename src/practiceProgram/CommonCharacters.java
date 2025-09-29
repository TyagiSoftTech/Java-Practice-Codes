package practiceProgram;

import java.util.Arrays;
import java.util.List;

public class CommonCharacters {
    public static void main(String[] args) {
        List<String> str = List.of("ram", "samu", "maar", "arm", "musa", "hari", "hyt");

        for (String s : str) {
            for (String s1 : str) {
                char[] chars1 = s.toCharArray();
                char[] chars2 = s1.toCharArray();
                Arrays.sort(chars1);
                Arrays.sort(chars2);
                if (Arrays.equals(chars1, chars2) && !s.equals(s1)) {
                    System.out.println("Common characters in " + s + " and " + s1 + ": " + s);
                }
            }
        }
        System.out.println("Using Stream API to find common characters in List:");


        //Using stream API
        str.stream()
                .flatMap(s -> str.stream()
                        .filter(s1 -> !s.equals(s1) && areAnagrams(s, s1))
                        .map(s1 -> s))
                .distinct()
                .forEach(common -> System.out.println("Common characters: " + common));
    }
    public static boolean areAnagrams(String s1, String s2) {
        if (s1.length() != s2.length()) return false;
        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        return Arrays.equals(arr1, arr2);
    }

}
