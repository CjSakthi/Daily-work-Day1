package ExceptionHandling;

public class exception2 {
    public static void main(String[] args) {

        try {
            int arr[] = new int[3];
            arr[5] = 10;
        }
        catch (ArithmeticException e){
            System.out.println(e);
        }
        catch (ArrayIndexOutOfBoundsException E){
            System.out.println(E);
        }
        finally {
            System.out.println("code completed");
        }
    }
}
