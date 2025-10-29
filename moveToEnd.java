import java.util.*;
public class moveToEnd {
    public static void moveAllX(String str, int ind, int count, String nstr){
        if(ind == str.length()){
            for(int i=0; i<count; i++){
                nstr += 'x';
            }
            System.out.println(nstr);
         return;
        }
         char curr = str.charAt(ind); 
        if(curr == 'x'|| curr == 'X'){
         count++;
         moveAllX(str,ind+1,count,nstr);
        }
        else{
         nstr += curr;
         moveAllX(str,ind+1,count,nstr);
        }
     }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String");
        String str = sc.nextLine();
        moveAllX(str,0,0,"");
        sc.close();
    }
}