import java.util.Scanner;

public class arraySortedOrNot {
    public static boolean isSorted(int a[],int ind){
        if(ind == a.length-1){
            return true;
        }
        if(a[ind]<a[ind+1]){
            return isSorted(a,ind+1);
        }
        else{
            return false;
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Array size");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("Enter the Array");
        for(int i=0; i<n; i++){
             a[i] = sc.nextInt();
        }
        System.out.println(isSorted(a,0));
        sc.close();
    }
}
