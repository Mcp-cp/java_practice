/* class Engineer{
    public void work(){
        System.out.println("engineer works");
    }
}
class SoftwareEngineer extends Engineer{
    @Override
    public void work(){
        System.out.println("software engineer develop & maintain s/w");
    }
}
class civilEngineer extends Engineer{
    @Override
    public void work(){
        System.out.println("civil engineer develops infrastructure");
    }
}
public class Polymorphism {
    public static void main(String args[]){
        Engineer eng=new SoftwareEngineer();
        Engineer e=new civilEngineer();
        eng.work();
        e.work();
    }
}   */

class vehicle{
    void run(){
        System.out.println("vehicle moves ");
    }
}
class car extends vehicle{
    public void run(){
        System.out.println("in car people can have comfortable journey");
    }
}
class bike extends vehicle{
    void run(){
        System.out.println("bike is for riding only 2 person");
    }
}
public class Polymorphism{
    public static void main(String args[]){
        vehicle v=new car();
        vehicle ve=new bike();
        v.run();
        ve.run();
    }
}



