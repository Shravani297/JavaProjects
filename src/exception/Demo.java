package exception;

public class Demo {
    public static void main(String[] args) {
        try{
            System.out.println("Before Exception");
            String s=null;

            System.out.println(s.length());
            System.out.println("After Exception");
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
        finally{
            System.out.println("Before Execution");
            System.exit(0);
            System.out.println("After Execution");


        }
    }
}
