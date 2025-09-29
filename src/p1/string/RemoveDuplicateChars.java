package p1.string;

import java.util.stream.Collectors;

public class RemoveDuplicateChars {

    public static void main(String[] args) {
        String name  = "dinesh chand tyagi";

        //total count words
        System.out.println(name);
        System.out.println(name.length());

        //print and count without space
        String c = name.chars().filter(ch -> ch != ' ')
                .mapToObj(ch -> String.valueOf((char) ch))
                .collect(Collectors.joining());
        System.out.println(c);
        System.out.println(c.length());

        //remove duplicate char with space
        String withoutDuplicate = name.chars()
                .filter(ch -> ch != ' ')
                .distinct()
                .mapToObj(ch -> String.valueOf((char) ch))
                .collect(Collectors.joining());
        System.out.println(withoutDuplicate);
        System.out.println("total count without space and duplicates : "+withoutDuplicate.length());

        //remove duplicates only

        String removeDuplicates = name.chars()
                .distinct()
                .mapToObj(ch -> String.valueOf((char)ch))
                .collect(Collectors.joining());
        System.out.println(removeDuplicates);
        System.out.println("total count without duplicates with space : "+removeDuplicates.length());
    }
}
