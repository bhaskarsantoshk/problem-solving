package takeUForward.sprint1.basic_math;

public class PalindromeNumber {
    public boolean isPalindrome(int n) {
        if ( n < 0) return false;
        return n == reverse(n);

    }

    private int reverse(int n) {
        int rev = 0;
        while ( n > 0){
            rev = rev * 10+ ( n %10) ;
            n/=10;
        }
        return rev;
    }
}
