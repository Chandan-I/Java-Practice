import java.util.Scanner;

public class keypad_Combination {
    public static String[] keypad = {".","abc","def","ghi","jkl","mno","pqrs","tu","vwx","yz"};
    public static void keypadComb(String str, int ind, String combination){
        if(ind == str.length()){
            System.out.println(combination);
            return;
        }

        char currChar = str.charAt(ind);
        String mapping = keypad[currChar - '0'];
        for(int i = 0; i < mapping.length() ; i++){
            keypadComb(str, ind+1, combination+mapping.charAt(i));
        }
    }
    public static void main(String args[]){
        System.out.println("Enter the Number");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        keypadComb(str, 0,"");
        sc.close();
    }
}
