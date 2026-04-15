package ExceptionHandling;

class Addition{
    public int add(int a, int b){
        return a/b;
    }
}

public class exception {
    public static void main(String[] args) {
        Addition obj=new Addition();

        try {
            System.out.println(obj.add(10, 0));
        }
        catch (ArithmeticException e){
            System.out.println(e);
        }
        finally {
            System.out.println("Function Ended");
        }
    }
}
