package takeUForward.sprint1.basic_math;

public class LCM {
    public int LCM(int n1, int n2) {
        int maxNum = Math.max(n1, n2);
        int i =1;
        while (true){
            int multiple = i * maxNum;
            if ( n1 % multiple == 0 && n2 % multiple == 0) return multiple;
            i++;
        }
    }
}
