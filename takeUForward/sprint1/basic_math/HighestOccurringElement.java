package takeUForward.sprint1.basic_math;

import java.util.HashMap;
import java.util.Map;

public class HighestOccurringElement {
    public int mostFrequentElement(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for ( int num: nums) map.put(num, map.getOrDefault(num,0)+1);
        int res = -1, freq= 0;
        for ( int num: map.keySet()){
            if ( freq < map.get(num)) {
                freq = map.get(num);
                res = num;
            } else if ( freq == map.get(num)){
                res = Math.min( res, num);
            }
        }
        return res;
    }
}
