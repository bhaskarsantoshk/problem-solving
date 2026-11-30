package takeUForward.sprint1.basic_math;

public class ReturnTheLargestDigitInANumber {
    public int largestDigit(int n) {
        int res = 0;
        while ( n > 0){
            res = Math.max(res, n%10);
            n/=10;
        }
        return res;
    }
}

