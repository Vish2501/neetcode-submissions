class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        System.out.println(Arrays.deepToString(intervals));
        List<int[]> res = new ArrayList<>();
        int[] last = null;
        int count = 0;
        for (int[] inter : intervals) {
            if (res.isEmpty() || inter[0] >= last[1]) {
                last = new int[] {inter[0], inter[1]};
                res.add(last);
            } else if (inter[0] < last[1]) {
                count++;
            }
        }

        return count;
    }
}
