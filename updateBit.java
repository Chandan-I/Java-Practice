import java.util.Scanner;

public class updateBit {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number N");
        int n = sc.nextInt();
        System.out.println("Enter the position(i)");
        int pos = sc.nextInt();
        System.out.println("Enter what to update(0 or 1)");
        int oper = sc.nextInt();
        int bitMask = 1<<pos;
        int newNumber;
       if(oper == 1){
        newNumber = bitMask | n;
       }
       else{
        int newbitMask = ~(bitMask);
        newNumber = newbitMask & n;
       }
       System.out.println(newNumber);
       sc.close();
    }
}
