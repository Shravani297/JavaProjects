package string;

public class demo {
    public static void main(String[] args) {
        String demo =" Code Crafters";
        System.out.println(demo.substring(0,4));
        System.out.println(demo.substring(5,13));
        System.out.println(demo.toUpperCase());
        System.out.println(demo.toLowerCase());

        String name=" Shravani ";
        System.out.println(name.trim());
        String word =" Hello World ";
        System.out.println(word.contains("Hello"));
        String nam = "Hello World";
        System.out.println(nam.replace("e","a"));
        System.out.println(nam.replace("Hello","Code"));

    }
}
