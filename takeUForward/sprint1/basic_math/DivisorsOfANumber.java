package takeUForward.sprint1.basic_math;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class DivisorsOfANumber {
    public int[] divisors(int n) {
        List<Integer> list = new ArrayList<>();
        for ( int i=1; i<=n/i; i++){
            if ( n % i == 0){
                list.add(i);
                if ( i != n/i ) list.add(n/i);
            }
        }
        Collections.sort(list);
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}
