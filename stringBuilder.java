public class stringBuilder {
    public static void main(String args[]){
        StringBuilder sb = new StringBuilder("Chandan");
        System.out.println(sb);
        // Print single character
        System.out.println(sb.charAt(4));
        //set different char at any index
        sb.setCharAt(6,'a');
        System.out.println(sb);
        //inserting the character at given index
        sb.insert(7,'n');
        System.out.println(sb);
        //deletion of character or substring from the given string
        sb.delete(4,6);
        System.out.println(sb);
        //appending
        sb.append("1");
        sb.append('r');
        sb.append('a');
        sb.append('j');
        System.out.println(sb);
        //length of the string
        System.out.println(sb.length());
        //reverse of string
         for(int i = 0; i<sb.length()/2; i++){
            int front = i;
            int back = sb.length()-1-i;

            char frontChar = sb.charAt(front);
            char backChar = sb.charAt(back);
            sb.setCharAt(front,backChar);
            sb.setCharAt(back, frontChar);
         }
         System.out.println(sb);
    }
}
