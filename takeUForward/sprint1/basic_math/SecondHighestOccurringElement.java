package takeUForward.sprint1.basic_math;

import java.util.HashMap;
import java.util.Map;

public class SecondHighestOccurringElement {
    public int secondMostFrequentElement(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for ( int num: nums) map.put(num, map.getOrDefault(num, 0)+1);

        int first = -1, freq1 = 0;
        int second = -1, freq2 = 0;

        for ( int num: map.keySet()){
            if ( freq1 < map.get(num) && first == second){
                freq1 = map.get(num);
                first = num;
            } else if ( freq1 < map.get(num)){
                freq2 = freq1;
                second = first;
                freq1 = map.get(num);
                first = num;
            }
        }
        return 0;
    }
}
