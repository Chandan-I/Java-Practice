import java.util.Scanner;

public class recursion1 {
    public static void printNumber(int n){
        if(n==0)
        return;
        System.out.print(n+" ");
        printNumber(n-1);
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter N value");
        int n = sc.nextInt();
        printNumber(n);
        sc.close();
    }
}
