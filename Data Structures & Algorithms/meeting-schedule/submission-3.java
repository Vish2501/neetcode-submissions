/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {

        intervals.sort((a,b)->Integer.compare(a.start,b.start));
        System.out.println(intervals);
        Interval last = null;

        for(Interval inter: intervals){
            if(last == null || inter.start>=last.end){
                last = inter;

            }
            else{
                return false;
            }
        }



        return true;
        

    }
}
