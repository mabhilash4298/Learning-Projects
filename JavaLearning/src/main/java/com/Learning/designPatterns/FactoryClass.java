package com.Learning.designPatterns;
public class FactoryClass {

    /**
    *This the Factory Class which will control the object creation based on the input Text
    *
     */

    public Shape factoryClass(String classType){
        if(classType.equalsIgnoreCase("cricle")) {
            return new Cricle();
        }else if(classType.equalsIgnoreCase("triangle")) {
            return  new Triangle();

        }

        throw new IllegalArgumentException("Invalid shape type: " + classType);

    }




}

/*
It is the Interface which we will have all unimpletmented Methods
 */
interface  Shape {
    void draw();

}


class Cricle implements Shape{

    @Override
    public void draw() {
        System.out.println("Cricle Object is created");

    }
}

class Triangle implements Shape{

    @Override
    public void draw() {
        System.out.println("Triangle Object is Created");

    }

}


