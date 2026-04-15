package OOPsconcepts.Abstraction;

abstract class demo{
    abstract void name();
}

class memo extends demo{
    void name(){
        System.out.println("Enter your name");
    }
}

class momo extends demo{
    void name(){
        System.out.println("Name is Sakthi");
    }
}
public class absrtraction {
    public static void main(String[] args) {
        demo obj1;

        obj1=new memo();
        obj1.name();

        obj1=new momo();
        obj1.name();
    }
}
