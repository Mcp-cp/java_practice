class Annimal {
    void sound() {
        System.out.println("animal makes sound");
    }
}
class Dog extends Annimal{
    void sound(){
        System.out.println("dog barks");
    }
}
class Cat extends Annimal{
    void sound(){
        System.out.println("cat meows");
    }
}
public class Upcasting {
    public static void main(String args[]){
        Annimal a=new Dog(); //upcasting
        a.sound();
        Annimal b=new Cat();        //calls cat method
        b.sound();

    }
}





















