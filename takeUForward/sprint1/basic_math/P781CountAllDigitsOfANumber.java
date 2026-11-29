package takeUForward.sprint1.basic_math;

public class P781CountAllDigitsOfANumber {
    public int countDigit(int n) {
        int count = 0;
        while (n > 0){
            n /= 10;
            count++;
        }
        return count;
    }
}
