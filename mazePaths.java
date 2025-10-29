import java.util.Scanner;

public class mazePaths {
    public static int countPaths(int i, int j, int n, int m){
        if(i==n || j==n){
            return 0;
        }
        if(i == n-1 && j == m-1){
            return 1;
        }
        int downPaths = countPaths(i, j+1, n,m);
        int rightPaths = countPaths(i+1, j, n, m);
        return rightPaths+downPaths;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter N value");
        int n = sc.nextInt();
        System.out.println("Enter M value");
        int m = sc.nextInt();
        int total = countPaths(0,0,n,m);
        System.out.println(total);
        sc.close();
    }
}
