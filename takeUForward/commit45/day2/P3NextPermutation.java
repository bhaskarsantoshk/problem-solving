package takeUForward.commit45.day2;

public class P3NextPermutation {
    public void nextPermutation(int[] nums) {
        // 1 2 3 4
        // 1 2 4 3
        // 1 3 2 4
        // 1 3 4 2

        // // 1 3 2 4 7 9 0
        int index = -1;
        int n = nums.length;
        for ( int i=n-1; i >0; i--){
            if ( nums[i] > nums[i-1]){
                index = i-1;
                break;
            }
        }

        if ( index == -1) {
            reverse( nums, 0, n-1);
            return;
        }

        for ( int i=n-1; i>index; i--){
            if ( nums[i] > nums[index]){
                swap(nums, i , index);
                break;
            }
        }

        reverse(nums, index+1, n-1);

    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private void reverse(int[] nums, int i, int j) {
        while ( i < j){
            swap(nums, i++, j--);
        }
    }
}
