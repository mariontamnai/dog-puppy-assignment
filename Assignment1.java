class Dog {
   public void bark() {
       System.out.printIn("Dog makes a sound - barking");
   }
   
}

class Puppy extends Dog {
    @Override
    public void bark() {
        System.out.printIn("Puppy barks");
    }
}

public class Main {
    public static void main(String[] args) {
        Dog myDog = new Puppy();
        
        System.out.printIn("=== Dynamic Binding in Action ===");
        myDog.bark();