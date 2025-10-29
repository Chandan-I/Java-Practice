import java.util.Scanner;

public class FirstAndLastOccurence {
    public static int first = -1;
    public static int last = -1;
    public static void occurence(String str, int ind, char element){
        if(ind == str.length()){
            System.out.println("First found at "+first+" and Last found at "+last);
            return;
        }
        char curr = str.charAt(ind);
        if(curr == element){
            if(first == -1){
                first = ind;
            }
            else{
                last = ind;
            }
        }
        occurence(str,ind+1,element);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String");
        String str = sc.nextLine();
        occurence(str,0,str.charAt(0));
        sc.close();
    }
}
