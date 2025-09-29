package p1.integer;

import java.util.Arrays;

public class Array2D {
    public static void main(String[] args) {
        int[][] arr2D = {
                {1,0,0},
                {0,1,0},
                {0,1,1}
        };
        int[][] arr = Arrays.stream(arr2D)
                .map(a -> Arrays.stream(a)
                        .map(c -> c == 0 ? 2 : c).toArray())
                .toArray(int[][] ::new);
        for (int[] row : arr){
            System.out.println(Arrays.toString(row));
        }
        System.out.println(Arrays.deepToString(arr));
    }
}
