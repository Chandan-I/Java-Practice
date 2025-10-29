import java.util.Scanner;

public class GCD {
    public static int Solution(int a, int b){
        while(a!=b){
            if(a>b)
              a=a-b;
            else 
              b=b-a;
        }
        return a;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a value");
        int a = sc.nextInt();
        System.out.println("Enter b value");
        int b = sc.nextInt();
        int re = Solution(a,b);
        System.out.println("GCD of "+a+" and "+b+" is "+re);
        sc.close();
    }
}
