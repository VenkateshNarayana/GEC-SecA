package testingaccess;

import inheritance.Animal;

public class TestingAccessSpecifiers {
    public static void main(String[] args) {
        Animal a1 = new Animal();
        a1.name = "Animal";
        a1.eat();
    }
}
