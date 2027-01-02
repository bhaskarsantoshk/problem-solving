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
            int freq = map.get(num);
            if ( freq > freq1){
                second = first;
                freq2 = freq1;
                first = num;
                freq1 = freq;
            } else if ( freq == freq1){
                first = Math.min( first, num);
            } else if ( freq > freq2){
                freq2 = freq;
                second = num;
            } else if ( freq == freq2){
                second = Math.min(second, num);
            }
        }
        return second;
    }
}
