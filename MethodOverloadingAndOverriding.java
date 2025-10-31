//Q12 Program illustrating Method Overloading and Method Overriding.
public class MethodOverloadingAndOverriding {
    public static void main(String[] args) {
        System.out.println("Method Overloading:");
        Calculator calc = new Calculator();
        System.out.println("Sum of 5 and 10: " + calc.add(5, 10));
        System.out.println("Sum of 5, 10, and 15: " + calc.add(5, 10, 15));
        
        System.out.println("\nMethod Overriding:");
        Animal animal = new Animal();
        animal.sound();
        
        Dog dog = new Dog();
        dog.sound();
    }
}

// Method Overloading
class Calculator {
    int add(int a, int b) {
        return a + b;
    }
    
    int add(int a, int b, int c) {
        return a + b + c;
    }
}

// Method Overriding
class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks: Woof");
    }
}