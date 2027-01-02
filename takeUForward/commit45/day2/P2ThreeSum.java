package takeUForward.commit45.day2;

import java.util.*;

public class P2ThreeSum {
    public List<List<Integer>> threeSumBetter(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Set<String> set = new HashSet<>();
        int n = nums.length;
        for (int i=0; i< n-2; i++){
            Map<Integer, Integer> map = new HashMap<>();
            for ( int j=i+1; j<n; j++){
                int target = -(nums[i] + nums[j]);
                if ( map.containsKey(target)){
                    List<Integer>  t = Arrays.asList(nums[i], nums[j], target);
                    Collections.sort(t);
                    String triplet = t.get(0) + " "+ t.get(1)+" "+ t.get(2);
                    if ( set.contains(triplet)) continue;
                    else {
                        result.add(new ArrayList<>(t));
                        set.add(triplet);
                    }
                }
                map.put(nums[j], j);
            }
        }
        return result;
    }


    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        int n = nums.length;
        for ( int i=0; i<n; i++){
            if ( i > 0 && nums[i] == nums[i-1] ) continue;
            int j = i+1;
            int k = n-1;
            while ( j < k){
                int sum = nums[i] + nums[j] + nums[k];
                if ( sum == 0){
                    List<Integer> list = Arrays.asList(nums[i], nums[j], nums[k]);
                    result.add(list);
                    j++; k--;
                    while ( j < k && nums[j] == nums[j-1]) j++;
                    while ( j < k && nums[k] == nums[k+1]) k--;
                } else if ( sum < 0) j++;
                else k--;
            }
        }
        return result;
    }
}
