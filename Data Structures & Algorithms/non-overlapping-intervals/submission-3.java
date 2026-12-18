class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> {
            return a[1] - b[1];
        });
        LinkedList<int[]> list = new LinkedList<>();
        int minRemovals = 0;
        list.add(intervals[0]);

        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < list.getLast()[1]) {
                minRemovals++;
                continue;
            }
            list.add(intervals[i]);
        }

        return minRemovals;
    }
}

// O(nlgn)
// Sort intervals by start time
// Make a linked list, add the first element.
// Iterate from i = 1 to intervals.length - 1
// If current interval overlaps with the last interval in the linked list, skip it and increment ans
