package takeUForward.commit45.day1;

public class P4MaximumProductSubarrayInAnArray {
    public int maxProduct(int[] nums) {
        int pfx = 1, sfx = 1;
        int max = Integer.MIN_VALUE;
        for ( int i=0; i< nums.length; i++){
            if ( pfx == 0)  pfx = 1;
            if ( sfx == 0 ) sfx = 1;
            pfx *= nums[i];
            sfx *= nums[nums.length-i-1];
            max = Math.max(max, Math.max(pfx, sfx));
        }

        return max;
    }
}
