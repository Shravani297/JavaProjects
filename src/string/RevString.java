package string;

public class RevString {
    public static void main(String[] args) {
        String str = "Code Crafters";

        for (int i = str.length()-1; i>=0 ;i--)
        {
            System.out.println(str.charAt(i));
        }
    }

}
