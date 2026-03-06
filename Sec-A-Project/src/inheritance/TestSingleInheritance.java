package inheritance;

public class TestSingleInheritance {
    public static void main(String[] args) {
        Animal a1 = new Animal();
        a1.name = "Animal";
        a1.eat();

        Dog d1 = new Dog();
        d1.name = "Rocky";
        d1.eat();
        d1.bark();

        Cat c1 = new Cat();
        c1.name = "Flexy";
        c1.eat();
        c1.meow();

    }
}
