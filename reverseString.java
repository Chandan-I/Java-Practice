import java.util.Scanner;

public class reverseString {
    public static void rev(String str, int i){
        if(i == 0){
            System.out.print(str.charAt(i));
            return;
        }
        System.out.print(str.charAt(i));
        rev(str,i-1);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String");
        String str = sc.nextLine();
        rev(str,str.length()-1);
        sc.close();
    }
}
