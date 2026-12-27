class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)-> Integer.compare(a[0],b[0]));
        List<int[]> res = new ArrayList<>();
        int[] last = null;

        for(int[] inter: intervals){
            if(res.isEmpty()|| inter[0]> last[1]){
                last = new int[]{inter[0], inter[1]};
                res.add(last);
            }
            else{
                 last[1] = Math.max(last[1], inter[1]);
            }
        }

        return res.toArray(new int[0][]);
        
    }
}
