package takeUForward.sprint1.basic_math;

public class CheckForPrimeNumber {
    public boolean isPrime(int n) {
        if ( n < 2) return false;
        for(int i=2; i <= n/i; i++){
            if ( n % i == 0) return false;
        }
        return true;
    }
}
