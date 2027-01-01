package takeUForward.commit45.day1;

import java.util.HashMap;
import java.util.Map;

public class P1MajorityElementI {
    public int majorityElementBruteForce(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        for ( int num: nums){
            freq.put(num, freq.getOrDefault(num,0)+1);
        }
        int n = nums.length;
        for ( int key: freq.keySet()){
            if ( freq.get(key) > n/2) return key;
        }
        return -1;
    }

    public int majorityElement(int[] nums) {
        int candidate = nums[0];
        int count = 0;
        int n = nums.length;
        for ( int i=1; i<n; i++){
            if ( nums[i] == candidate) count++;
            else {
                count--;
                if ( count == 0) {
                    candidate = nums[i];
                    count=1;
                }
            }
        }
        count = 0;
        for ( int i=0; i<n; i++){
           if ( nums[i] == candidate) count++;
        }

        return count > n/2 ? candidate:-1;
    }
}
