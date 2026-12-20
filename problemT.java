import java.util.Scanner;
 
public class problemT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        long A = sc.nextLong();
        long B = sc.nextLong();
        long C = sc.nextLong();
        
        long x = A;
        long y = B;
        long z = C;
        
        long temp;
        
        if (x > y) {
            temp = x;
            x = y;
            y = temp;
        }
        
        if (x > z) {
            temp = x;
            x = z;
            z = temp;
        }
        
        if (y > z) {
            temp = y;
            y = z;
            z = temp;
        }
        
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
        System.out.println();
        System.out.println(A);
        System.out.println(B);
        System.out.println(C);
    }
}
