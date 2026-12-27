class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        System.out.println(Arrays.deepToString(intervals));

        int[] last = null;
        int count = 0;
        for (int[] inter : intervals) {
            if (last == null || inter[0] >= last[1]) {
                last = inter;
            } else {
                count++;
                if (inter[1] < last[1]) {
                    last = inter; // keep the one that ends sooner
                }
            }
        }
                return count;
    }
}