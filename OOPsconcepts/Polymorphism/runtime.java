package OOPsconcepts.Polymorphism;

class Animal {
    public void sound() {
        System.out.println("Animal make sound");
    }
}

class Dog extends Animal{
    public void sound(){
        System.out.println("Dog barks");
    }
}

class cat extends Animal{
    public void sound(){
        System.out.println("Cat meow");
    }
}


public class runtime {
    public static void main(String[] args) {
        Animal obj1=new Dog();
        Animal obj2=new cat();
        obj1.sound();
        obj2.sound();
    }
}
