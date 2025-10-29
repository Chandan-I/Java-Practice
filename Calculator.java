import java.util.*;
public class Calculator {
public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter First Number");
    int a = sc.nextInt();
    System.out.println("Enter Second Number");
    int b = sc.nextInt();
    System.out.println("Enter The operator");
    char c = sc.next().charAt(0);
    int re;
    switch (c) {
        case '+': 
            re = a+b;
            System.out.println(re);
            break;
        case '-':
             re = a-b;
             System.out.println(re);
             break;
        case '*':
            re = a*b;
            System.out.println(re);
            break;
            case '/':
            re = a/b;
            System.out.println(re);
            break;
        default:
        System.out.println("Wrong Operator");
            break;
    }
    sc.close();
}
    
}
