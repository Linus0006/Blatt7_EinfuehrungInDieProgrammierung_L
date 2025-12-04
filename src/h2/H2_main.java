package h2;


import java.util.Arrays;

public class H2_main {

    public static int [] change (int [] a, int [] b, int start, int end){
        if (end > start && Arrays.compare(a,b) != 0) {
            int[] newArray = Arrays.copyOf(a, a.length);
            return newArray;
        }

        if (end <= start){
            int [] empty = new int [0];
            return empty;
        }
        int [] sortedArray = Arrays.copyOf(a, a.length);
        Arrays.sort(sortedArray);
        sortedArray = Arrays.copyOfRange(sortedArray,start, end);
        return sortedArray;

    }
}
