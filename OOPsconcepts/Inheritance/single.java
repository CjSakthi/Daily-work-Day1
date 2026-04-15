package OOPsconcepts.Inheritance;

class a{
    void first(){
        System.out.println("Form A class ");
    }
}

class b extends a{
    void second(){
        System.out.println("From B class");
    }
}

public class single {
    public static void main(String[] args) {
        b obj=new b();
        obj.first();
        obj.second();

    }
}
