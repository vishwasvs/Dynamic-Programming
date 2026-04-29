import java.util.Scanner;

public class Fibonacci {

    public static int  fib(int n)
    {
        int prev2 = 0;
        int prev = 1;

        for(int i=2; i<=n;i++)
        {
            int curi = prev +prev2;
            prev2 = prev;
            prev = curi;
        }
    return prev;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int res = fib(n);
        System.out.println(res);

        sc.close();
    }
    
}