package takeUForward.commit45.day1;

import java.util.ArrayList;
import java.util.List;

public class P3MajorityElementII {
    public List<Integer> majorityElementTwo(int[] nums) {
        int candidate1 = 0, count1 = 0;
        int candidate2 = 0, count2 = 0;
        for ( int num: nums){
            if ( count1 == 0 && num != candidate2){
                candidate1 = num;
                count1 =1;
            } else if ( count2 == 0 && num != candidate1){
                candidate2 = num;
                count2 = 1;
            } else if ( num == candidate1) count1++;
            else if ( num == candidate2) count2++;
            else {
                count1--;
                count2--;
            }
        }

        List<Integer> res = new ArrayList<>();
        int n = nums.length;
        count1 = count2 = 0;
        for ( int num: nums){
            if ( num == candidate1) count1++;
            else if ( num == candidate2) count2++;
        }

        if ( count1 > n/3) res.add(candidate1);
        if ( !res.isEmpty() && res.get(0) == candidate2) return res;
        if ( count2 > n/3) res.add(candidate2);
        return res;
    }

    public int majorityElement(int [] nums){
        int count = 0, cand = 0;
        for ( int num: nums){
            if ( count == 0) {
                count = 1;
                cand = num;
            } else if ( num == cand ) count++;
            else count --;
        }

        // check if the number is majority num

        return cand;
    }

}
