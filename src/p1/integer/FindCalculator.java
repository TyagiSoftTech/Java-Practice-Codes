package p1.integer;

public class FindCalculator {

    @FunctionalInterface
    interface Calculator {
        int operation(int a, int b);
    }

    public static void main(String[] args) {

        Calculator sum = Integer::sum;
        Calculator sub = (a,b) -> a-b;
        Calculator div = (a,b) -> a/b;
        Calculator mod = (a,b) -> a%b;
        Calculator multiply = (a,b) -> a*b;
        System.out.println("Sum : "+sum.operation(8,6));
        System.out.println("Sub : "+sub.operation(8,6));
        System.out.println("Div : "+div.operation(8,6));
        System.out.println("Mod : "+mod.operation(8,6));
        System.out.println("Multiply : "+multiply.operation(8,6));
    }
}
