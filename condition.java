import java.util.*;
public class condition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        if(x >= 18){
            System.out.println("Adult");
        }
        else{
            System.out.println("Not Adult");
        }
        sc.close();
    }
}