import java.util.Scanner;

public class placeTiles {

  public static int tilesPlace(int n, int m){
    if(n == m){
        return 2;
    }
    if(n<m){
        return 1;
    }
    int verPlace = tilesPlace(n-m, m);
    int horPlace = tilesPlace(n-1, m);
    return verPlace+horPlace;
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter N and M value");
    int n = sc.nextInt();
    int m = sc.nextInt();
    int re = tilesPlace(n, m);
    System.out.print("Total no of ways to place the tiles are:  ");
    System.out.println(re);
    sc.close();
  }
}
