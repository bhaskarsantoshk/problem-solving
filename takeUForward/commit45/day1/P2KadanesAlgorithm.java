package takeUForward.commit45.day1;

public class P2KadanesAlgorithm {
    public int maxSubArrayBruteForce(int[] nums) {
        int max = Integer.MIN_VALUE;
        int n = nums.length;
        for ( int i=0; i<n; i++){
            int sum = 0;
            for ( int j=i; j<n; j++){
                sum += nums[j];
                max = Math.max( sum, max);
            }

        }
        return max;
    }

    public int maxSubArray(int[] nums) {
        int sum = nums[0];
        int max = nums[0];
        for ( int i=1; i<nums.length; i++){
            sum = Math.max(nums[i], sum+ nums[i]);
            max = Math.max(max, sum);
        }
        return max;
    }

}
