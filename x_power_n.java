import java.util.*;
public class x_power_n {
    public static int power(int x,int n){
        if(n==0)
        return 1;
        if(x==0)
        return 0;
        int y = power(x,n-1);
        int xpow = y * x;
        return xpow;
    }
    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter N value");
    int n = sc.nextInt();
    System.out.println("Enter X value");
    int x = sc.nextInt();
    int re = power(x,n);
    System.out.println(x +" power "+ n +" is " +re);
    sc.close();
    }
}
