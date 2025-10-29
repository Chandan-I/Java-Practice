import java.util.Scanner;

public class guestCall {
    public static int callGuest(int n){
        if(n<=1){
            return 1;
        }
        int w1 = callGuest(n-1);//single
        int w2 = (n-1)*callGuest(n-2);
        return w1+w2;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of guests");
        int n = sc.nextInt();
        int re = callGuest(n);
        System.out.println(re);
        sc.close();
    }
}
