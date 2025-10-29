import java.util.*;
public class eg {
    public static void main(String[] args) {
        Scanner raj = new Scanner(System.in);

       StringBuilder sb = new StringBuilder("World");
       for(int i=0; i<sb.length()/2; i++){
            char front = sb.charAt(i);
            char back = sb.charAt(sb.length()-1-i);
            sb.setCharAt(i, back);
            sb.setCharAt(sb.length()-1-i, front);
       }
       System.out.println(sb);

    }
}
