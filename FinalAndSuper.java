//Q14 Program illustrating use of Final and Super keyword.
public class FinalAndSuper {
    public static void main(String[] args) {
        Dog dog = new Dog("Tweeter", "Indie");
        dog.display();
    }
}

class Animal {
    final String species = "Mammal";  // final keyword - value cannot be changed
    String name;
    
    Animal(String name) {
        this.name = name;
    }
    
    void show() {
        System.out.println("Name: " + name);
        System.out.println("Species: " + species);
    }
}

class Dog extends Animal {
    String breed;
    
    Dog(String name, String breed) {
        super(name);  // super keyword - calls parent class constructor
        this.breed = breed;
    }
    
    void display() {
        super.show();  // super keyword - calls parent class method
        System.out.println("Breed: " + breed);
    }
}