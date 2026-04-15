package OOPsconcepts.Polymorphism;


class calculater{
    public int add1(int a,int b){
        return a+b;
    }

    public int add1(int a,int b, int c){
        return a+b+c;
    }
}

public class compiletime {
    public static void main(String[] args) {
        calculater obj1=new calculater();
        System.out.println("Sum of 2 num = "+obj1.add1(1,2));
        System.out.println("Sum of 3 num = "+obj1.add1(1,2,3));

    }
}
