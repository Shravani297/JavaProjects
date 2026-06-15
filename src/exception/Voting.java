package exception;

public class Voting {
    public static void main(String[] args) throws Exception {
        int age=17;
        if(age<=18){
            throw new Exception("Not valid for voting!!");
        }
        else {
            System.out.println("Valid for voting!!");
        }
    }
}
