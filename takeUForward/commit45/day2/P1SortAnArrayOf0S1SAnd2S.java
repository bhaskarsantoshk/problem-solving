package takeUForward.commit45.day2;

import java.util.Arrays;

public class P1SortAnArrayOf0S1SAnd2S {
    public void sortZeroOneTwoBruteForce(int[] nums) {
        Arrays.sort(nums);
    }

    // [1, 0, 2, 1, 0] start = 0, end =4, i = 0;
    // [1, 0, 2, 1, 0] start = 0, end =4, i = 1;
    // [0, 1, 2, 1, 0] start = 1, end =4, i = 1;
    // [0, 1, 2, 1, 0] start = 1, end =4, i = 2;
    // [0, 1, 0, 1, 2] start = 2, end =3, i = 2;
    // [0, 0, 1, 1, 2] start = 2, end =3, i = 3;
    // [0, 0, 1, 1, 2] start = 3, end =3, i = 3;

    public void sortZeroOneTwo(int[] nums) {
        int n = nums.length;
        int start = 0, end = n-1;
        int i = 0;
        while ( i <= end ){
            if ( nums[i] == 1) i++;
            else if ( nums[i] == 0) {
                swap(nums, i++, start++);
            } else if ( nums[i] == 2){
                swap(nums, i, end--);
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
