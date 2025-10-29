import java.util.Scanner;

public class clearBit {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number N");
        int n = sc.nextInt();
        System.out.println("Enter the position(i)");
        int pos = sc.nextInt();
        int bitMask = 1<<pos;
        int newNumber = ~(bitMask) & n;
        System.out.println(newNumber);
        sc.close();
    }
}
