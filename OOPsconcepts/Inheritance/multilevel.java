package OOPsconcepts.Inheritance;

class one{
    void a(){
        System.out.println("From One");
    }
}

class two extends one{
    void b(){
        System.out.println("From Two");
    }
}
class three extends two{
    void c(){
        System.out.println("From three");
    }
}

public class multilevel {
    public static void main(String[] args) {
        three obj1=new three();
        obj1.a();
        obj1.b();
        obj1.c();
    }
}
