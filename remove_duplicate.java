public class remove_duplicate {
    public static boolean[] map = new boolean[26];
    public static void removeDuplicates(String str, int ind, String nstr){
      if(ind == str.length()){
        System.out.println(nstr);
        return;
      }
        char curr = str.charAt(ind);
      if(map[curr - 'a'] == true){
        removeDuplicates(str, ind+1, nstr);
      }  
      else{
        nstr += curr;
        map[curr - 'a'] = true;
        removeDuplicates(str, ind+1, nstr);
      }
    }
    public static void main(String[] args) {
        String str = "abbccabddefg";
        removeDuplicates(str, 0, "");
    }
}
