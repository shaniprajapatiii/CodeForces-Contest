import java.util.Scanner;

public class PicnicForTwo {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int t = sc.nextInt();
      while(t-- > 0) {
         int l = sc.nextInt();
         int a = sc.nextInt();
         int b = sc.nextInt();
         System.out.println(l / (lcm(gcd(l, a), gcd(l, b))));
      }
      sc.close();
   }
   public static int gcd(int a, int b) {
      if(b == 0) return a;
      return gcd(b, a % b);
   }
   public static int lcm(int a, int b) {
      return (a * b) / gcd(a, b);
   }
}