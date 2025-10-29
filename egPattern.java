import java.util.Scanner;

public class egPattern {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number of waves");
        int waves = sc.nextInt();
        System.out.println("Enter N value");
        int n = sc.nextInt();
        for(int x= 1; x<=waves; x++){
        for(int i =1; i<=n; i++){
            for(int j=1; j<i; j++){
                System.out.print(" ");
            }
            System.out.print("*");
            System.out.println();
        } 
        for(int i =n; i>1; i--){
            for(int j=1; j<i; j++){
                System.out.print(" ");
            }
            System.out.print("*");
            System.out.println();
        } 
        System.out.println("*");
    }
    sc.close();
    }
}
