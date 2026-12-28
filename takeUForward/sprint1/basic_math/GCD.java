package takeUForward.sprint1.basic_math;

public class GCD {
    public int GCDBruteForce(int n1, int n2) {
        int gcd = Math.min(n1,n2);
        for ( int i=n2; i>=1; i--){
            if ( n1 % i == 0 && n2 % i == 0) {
                return i;
            }
        }
        return -1;
    }

    public int GCDBetter(int n1, int n2) {
        if ( n1 < n2 ) return GCDBetter(n2, n1);
        if ( n2 == 0) return n1;
        if ( n1 == 0) return n2;
        return GCDBetter(n1-n2, n2);
    }

    public int GCD(int n1, int n2) {
        while ( n1 != 0 && n2 != 0){
            if ( n1 > n2) n1 = n1%n2;
            else n2 = n2%n1;
        }
        return (n1 == 0) ? n2: n1;
    }
}
