import java.util.Scanner;

public class searchNumberArray {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size");
        int size = sc.nextInt();
        int array[] = new int[size];
        System.out.println("Enter array values");
        for(int i=0; i<size; i++){
            array[i] = sc.nextInt();
        }
        System.out.println("Enter the Number to be searched");
        int x = sc.nextInt();
        for(int i= 0; i<size; i++){
            if(array[i] == x){
                System.out.println("Index of "+x+" is "+i);
                break;
            }
        }
        sc.close();
    }
}
