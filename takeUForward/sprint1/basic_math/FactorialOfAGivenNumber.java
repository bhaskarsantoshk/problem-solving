package takeUForward.sprint1.basic_math;

public class FactorialOfAGivenNumber {
    public int factorial(int n) {
        if ( n == 1 || n == 0) return 1;
        int fact = 1;
        while ( n > 0){
            fact *= n;
            n--;
        }
        return fact;
    }
}
