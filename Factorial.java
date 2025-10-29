import java.util.Scanner;

public class Factorial {
    public static int findFactorial(int n){
        if(n<0){
            return 0;
        }
        int s=1;
        for(int i=1; i<=n; i++){
            s = s*i;
        }
        return s;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter N value");
        int n = sc.nextInt();
        int re = findFactorial(n);
        if(re==0){
            System.out.println("Invalid Input");
        }
        else
        System.out.println("Factorial of "+ n+ " is "+re);

        sc.close();
    }
}
