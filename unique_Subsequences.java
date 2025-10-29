import java.util.HashSet;
public class unique_Subsequences {
    public static void subsequence(String str, int ind, String nstr, HashSet<String> set){
        if(ind == str.length()){
            if(set.contains(nstr))
            return;
            else{
              System.out.println(nstr);
              set.add(nstr);
              return;  
            }
        }
        char curr = str.charAt(ind);
        subsequence(str, ind+1, nstr+curr, set);
        subsequence(str, ind+1, nstr, set);
    }
    public static void main(String[] args) {
        String str = "aaa";
        HashSet<String> set = new HashSet<>();
        subsequence(str, 0, "",set);
    }
}
