package exception;

public class NestedTryBlock {
    public static void main(String[] args) {
        try{
            int i=10/0;
            System.out.println(i);

         try{
             String s="Hello";
             System.out.println(s.length());
         }
         catch(Exception e){
             System.out.println(e);
         }
         }
        catch (Exception ee){
            System.out.println(ee);
        }
    }
}
