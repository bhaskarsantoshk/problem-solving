package takeUForward.sprint1.basic_math;

public class CountNumberOfOddDigitsInANumber {
    public int countOddDigit(int n) {
        int countOdd = 0;
        while ( n > 0){
            int rem = n % 10;
            if ( rem % 2 != 0) countOdd++;
            n /= 10;
        }
        return countOdd;
    }
}
