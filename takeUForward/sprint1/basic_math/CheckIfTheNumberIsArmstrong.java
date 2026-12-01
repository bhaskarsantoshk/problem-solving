package takeUForward.sprint1.basic_math;

public class CheckIfTheNumberIsArmstrong {
    public boolean isArmstrong(int n) {
        int numOfDigits = getDigitCount(n);
        int res = 0;
        int toCompare = n;
        while ( n!= 0){
            res += getPower(n%10, numOfDigits);
            n/=10;
        }
        return res==toCompare;
    }

    private int getPower(int num, int pow) {
        int res = 1;
        while ( pow-- > 0) {
            res *= num;
        }
        return res;
    }

    private int getDigitCount(int n) {
        int count = 0;
        while ( n > 0) {
            count++;
            n/=10;
        }
        return count;
    }
}
