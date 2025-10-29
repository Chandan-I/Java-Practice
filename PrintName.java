import java.util.Scanner;

public class PrintName {
   public static void printMyName(String name){
    System.out.println("From Method");
    System.out.println(name);
    return;
   }
   public static int sum(int a, int b){
    int re = a+b;
    return re;
   }
   public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Name");
    String name = sc.next();
    printMyName(name);
    System.out.println("Enter a value");
    int a = sc.nextInt();
    System.out.println("Enter b value");
    int b = sc.nextInt();
    int c = sum(a,b);
    System.out.println(c);
    sc.close();
   } 
}
