package OOPsconcepts.Inheritance;

class A{
    void First(){
        System.out.println("From First");
    }
}

class B extends A{
    void Second(){
        System.out.println("From Second");
    }
}

class C extends A{
    void Third(){
        System.out.println("From Third");
    }
}

public class Hierarchical {
    public static void main(String[] args) {
        C obj=new C();
        B obj2=new B();

        obj.First();
        obj.Third();

        obj2.First();
        obj2.Second();


    }
}
