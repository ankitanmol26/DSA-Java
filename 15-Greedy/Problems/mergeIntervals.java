
import java.util.Arrays;

class Solution {
    public int[][] merge(int[][] intervals) {

        // Step 1: Sort intervals based on starting point
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        // Step 2: Create a result array
        List<int[]> result = new ArrayList<>();

        // Step 3: Traverse intervals
        for (int[] interval : intervals) {

            // If result is empty OR no overlap
            if (result.isEmpty() || interval[0] > result.get(result.size() - 1)[1]) {
                result.add(interval);
            } 
            else {
                // Merge overlapping intervals
                int[] lastInterval = result.get(result.size() - 1);

                lastInterval[1] = Math.max(lastInterval[1], interval[1]);
            }
        }

        // Step 4: Convert List to 2D array
        return result.toArray(new int[result.size()][]);
    }
}
