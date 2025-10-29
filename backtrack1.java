public class backtrack1 {
    public static void permu(String str, String p, int ind){
       if(str.length()==0){
        System.out.println(p);
        return;
       }
        for(int i = 0; i<str.length(); i++){
            char curr = str.charAt(i);
            String nstr = str.substring(0,i) + str.substring(i+1);
            permu(nstr,p+curr,ind+1);
        }
    }
    public static void main(String[] args) {
        String str = "ABC";
        permu(str, "", 0);
    }
}
