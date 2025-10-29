public class stringCompare {
    public static void main(String args[]){
        String n1 = "Raj";
        String n2 = "Raj+";
        if(n1.compareTo(n2) == 0)
        System.out.println("Strings are equal");
        else
        System.out.println("Strings are not equal");
        if(n1==n2)
        System.out.println("Strings are equal");
        else
        System.out.println("Strings are not equal");
        String n3 = n2.substring(3);
        System.out.println(n3);
    }
}
