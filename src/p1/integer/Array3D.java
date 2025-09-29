package p1.integer;

import java.util.Arrays;

public class Array3D {
    public static void main(String[] args) {
        int[][][] arr3D = {
                {{1,1,0},{1,0,0}},
                {{0,0,1},{1,0,1}},
                {{0,1,1},{0,0,1}}
        };
        int[][][] update = Arrays.stream(arr3D)
                .map(arr -> Arrays.stream(arr)
                        .map(ar -> Arrays.stream(ar)
                                .map(a -> a == 0 ? 2 : a).toArray())
                        .toArray(int[][] :: new ))
                .toArray(int[][][] :: new);
        System.out.println(Arrays.deepToString(update));
        for (int[][] rows : update) {
            for (int[] row : rows){
                System.out.println(Arrays.toString(row));
            }
        }
    }
}
