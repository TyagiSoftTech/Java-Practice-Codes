package p1.integer;

import java.util.List;

public class FindTargetValue {
    public static void main(String[] args) {
        List<Integer> list = List.of(12,21,22,43,34,32,23,22,11,54,45,54,67,87,78,98);
        int target = 34;

        System.out.println(checkTargetValue(list,target));
    }

    private static boolean checkTargetValue(List<Integer> list, int target) {

        for (Integer value : list)
        {
            if (target == value) {
                return true;
            }
        }
        return false;
    }
}
