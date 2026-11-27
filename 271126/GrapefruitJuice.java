import java.util.*;

public class GrapefruitJuice {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int t = sc.nextInt();
      while (t-- > 0) {
         int n = sc.nextInt();
         int k = sc.nextInt();
         long p = sc.nextLong();
         long[] a = new long[n];
         long sum = 0;
         for (int i = 0; i < n; i++) {
            a[i] = sc.nextLong();
            sum += a[i];
         }
         Arrays.sort(a);
         long ans = sum;
         for(int i = 0; i + k <= n; i += k) {
            long tempSum = 0;
            for(int j = i; j < i + k; j++) {
               tempSum += a[j];
            }
            if(p >= tempSum) {
               ans += p - tempSum;
            } else {
               break;
            }
         }
         System.out.println(ans);
      }
      sc.close();
   }
}
