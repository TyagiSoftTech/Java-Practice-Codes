package practice_github_copilot;


@java.lang.FunctionalInterface
interface Squre {
    int squre(int a, int b);
  // Error -> Multiple non-overriding abstract methods found in interface
}

public class FunctionalInterface {
    public static void main(String[] args) {
        Squre multi = (a,b) -> a*b;
        System.out.println(multi.squre(4,5));
    }
}
