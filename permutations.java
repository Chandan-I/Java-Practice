import java.util.Scanner;

public class permutations {
    public static void printPer(String str, String permu){
        if(str.length()==0){
            System.out.println(permu);
            return;
        }
        for (int i=0; i<str.length(); i++){
            char curr = str.charAt(i);
            String nstr = str.substring(0,i) +str.substring(i+1);
            printPer(nstr, permu+curr);
        }
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String");
        String str = sc.nextLine();
        printPer(str, "");
        sc.close();
    }
}
