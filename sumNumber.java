import java.util.*;

public class sumNumber {
    public static void function(int n, int re){
        if(n==0){
            System.out.println(re);
            return;
        }
       re = re + n;
       function(n-1,re);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter N value");
        int n = sc.nextInt();
        function(n,0);
        sc.close();
    }
}
