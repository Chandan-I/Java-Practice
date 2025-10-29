public class subsequences {
    public static void subsequence(String str, int ind, String nstr){
        if(ind == str.length()){
            System.out.println(nstr);
            return;
        }
        char curr = str.charAt(ind);
        subsequence(str, ind+1, nstr+curr);
        subsequence(str, ind+1, nstr);
    }
    public static void main(String[] args) {
        String str = "abc";
        subsequence(str, 0, "");
    }
}
