package com.Learning.classes;

public class TestAnimals {
    public static void main(String[] args) {
        Animal a=new Horse();
        a.eat();

    }
}

class Animal {
    public void eat() {
        System.out.println("Generic Animal Eating Generically");
    }
}
class Horse extends Animal {
    public void eat() {

        System.out.println("Horse eating hay, oats, "
                + "and horse treats");
    }
}
