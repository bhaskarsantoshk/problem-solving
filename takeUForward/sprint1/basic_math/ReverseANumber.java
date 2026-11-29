package takeUForward.sprint1.basic_math;

public class ReverseANumber {
    public int reverseNumber(int n) {
        int reversedNum = 0;
        while (n > 0){
            int rem = n % 10;
            reversedNum = reversedNum * 10 + rem;
            n /= 10;
        }
        return reversedNum;
    }
}
