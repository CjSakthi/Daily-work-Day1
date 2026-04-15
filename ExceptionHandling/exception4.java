package ExceptionHandling;

class Test{
    void check() throws ArithmeticException{
        int a=10/0;
    }
}

public class exception4 {
    public static void main(String[] args) {
        Test t=new Test();
        try {
            t.check();
        }
        catch (ArithmeticException e){
            System.out.println(e);
        }
    }
}
