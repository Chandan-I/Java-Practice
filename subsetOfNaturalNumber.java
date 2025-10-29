import java.util.*;
public class subsetOfNaturalNumber {
    public static void printSubset(ArrayList<Integer> subset){
        for(int i=0; i<subset.size(); i++){
            System.out.print(subset.get(i)+" ");
        }
        System.out.println();
    }
    public static void findsubSet( int n, ArrayList<Integer>subset){
        if(n==0){
            printSubset(subset);
            return;
        }
        subset.add(n);
        findsubSet(n-1,subset);//add hoga
        subset.remove(subset.size()-1);
        findsubSet(n-1,subset);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter N value");
        int n = sc.nextInt();
        ArrayList<Integer> subset = new ArrayList<>();
        findsubSet(n, subset);
        sc.close();
    }
}
