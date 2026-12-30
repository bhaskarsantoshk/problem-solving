package takeUForward.sprint1.basic_math;

public class LCM {
    public int LCMBruteForce(int n1, int n2) {
        int maxNum = Math.max(n1, n2);
        int i =1;
        while (true){
            int multiple = i * maxNum;
            if ( n1 % multiple == 0 && n2 % multiple == 0) return multiple;
            i++;
        }
    }

    public int LCM(int n1, int n2) {
        return (n1* n2)/ gcd (n1,n2);
    }

    private int gcd(int n1, int n2) {
       while ( n1 !=0 && n2 != 0){
           if ( n1 > n2) n1 = n1%n2;
           else n2 = n2%n1;
       }
       return n1==0? n2: n1;
    }
}
