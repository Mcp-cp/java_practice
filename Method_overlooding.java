     class Swimmer {
     void swim(int meters){
         System.out.println("swimming"+meters+"meters");
     }
     void swim(String style){
         System.out.println("swimming in "+style);
     }
     void swim(int meters,String style){
         System.out.println("swimming "+meters+"meters using "+style+"style");
     }
}
public class Method_overlooding{
    public static void main(String args[]){
        Swimmer s=new Swimmer();
        s.swim(100);
        s.swim("freestyle");
        s.swim(200,"butterfly");
    }
}
