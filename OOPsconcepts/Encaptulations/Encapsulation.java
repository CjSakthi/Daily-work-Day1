package OOPsconcepts.Encaptulations;

class first{
    private String name;
    private int age;
    private int Sno=1;

    public void setName(String name){
        this.name=name;
    }

    public void setAge(int age){
        this.age=age;
    }

    public String getName(){
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getSno(){
        return Sno;
    }
}


public class Encapsulation {
    public static void main(String[] args) {
        first obj=new first();
        obj.setName("Sakthi");
        obj.setAge(23);

        System.out.println("Name:"+obj.getName());
        System.out.println("Age:"+obj.getAge());
        System.out.println("Sno"+ obj.getSno());

    }
}
