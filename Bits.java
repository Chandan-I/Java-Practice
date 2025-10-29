import java.util.Scanner;
//Get bit
public class Bits {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number N");
        int n = sc.nextInt();
        System.out.println("Enter the position(i)");
        int pos = sc.nextInt();
        int bitMask = 1<<pos;
        if((bitMask & n)==0){
            System.out.println("Bit is zero");
        }
        else{
            System.out.println("Bit is one");
        }
        sc.close();
    }
}
