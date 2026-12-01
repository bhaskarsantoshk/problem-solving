package takeUForward.sprint1.basic_math;

public class CheckForPerfectNumber {
    public boolean isPerfect(int n) {
        if (n <= 1) return false;
        int divisorSum = 1;
        for ( int i=2; i<=n/i; i++){
            if ( n % i == 0) {
                divisorSum += i;
                if ( i != n/i) divisorSum +=n/i;
            }
        }
        return divisorSum == n;
    }
}
