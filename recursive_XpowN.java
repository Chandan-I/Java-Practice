import java.util.Scanner;

public class recursive_XpowN {
   public static int power(int x, int n){
    if(n == 0)
    return 1;
    if(x == 0)
    return 0;
    if(n%2 == 0){
        return power(x,n/2)*power(x,n/2);
    }
    else{
        return power(x,n/2)*power(x,n/2)*x;
    }
   } 
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter X Value");
        int x = sc.nextInt();
        System.out.println("Enter N value");
        int n = sc.nextInt();
        int y = power(x,n);
        System.out.println(n+" to the power "+x+" is "+y);
        sc.close();
    }
}
