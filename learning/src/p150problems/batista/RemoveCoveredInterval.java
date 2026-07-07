package p150problems.batista;

import java.util.*;

public class RemoveCoveredInterval {
    public int removeCoveredIntervals(int[][] intervals) {
        Arrays.sort(intervals, (x, y) -> Integer.compare(x[0], y[0]));

        int[] prev = null;
        int counter = 0;
        for (int i = 0; i < intervals.length; i++) {
            int[] curr = intervals[i];
            if (prev == null) {
                counter++;
                prev = curr;
            } else if (prev[0] == curr[0]) {
                prev[1] = Math.max(curr[1], prev[1]);
            } else if (curr[1] > prev[1]) {
                prev = curr;
                counter++;
            }
        }
        return counter;
    }

    public static void main(String[] args) {
        int[][] intervals = new int[][]{{1, 4}, {3, 6}, {2, 8}};
        System.out.println(new RemoveCoveredInterval().removeCoveredIntervals(intervals));
    }
}
