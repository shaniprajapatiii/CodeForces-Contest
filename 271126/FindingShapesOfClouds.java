import java.util.*;

public class FindingShapesOfClouds {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int t = sc.nextInt();
      while(t-- > 0) {
         int n = sc.nextInt();
         String s = sc.next();
         if(n % 2 != 0) {
            System.out.println("NO");
            continue;
         }
         boolean found = true;
         for(int i = 0; i + 1< n; i++) {
            if(s.charAt(i) == s.charAt(i + 1)) {
               found = false;
               break;
            }
         }
         if(found) {
            System.out.println("NO");
         } else {
            System.out.println("YES");
         }
      }
      sc.close();
   }
}